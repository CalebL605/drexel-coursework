package agents.calebLiang;

import engine.core.MarioForwardModel;
import engine.core.MarioTimer;
import engine.helper.GameStatus;
import engine.helper.MarioActions;
import engine.helper.SpriteType;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Game-specific sensing/movement calculations; shared task memory lives in Blackboard. */
public final class MarioTaskSupport {
    public enum Goal { HOLE, PLATFORM, OBSTACLE, STOMP, EVADE, COIN, BLOCK }

    public static final class Target {
        public final float x, y;
        public final int type;

        public Target(float x, float y, int type) {
            this.x = x;
            this.y = y;
            this.type = type;
        }
    }

    public static final class JumpPlan {
        public final List<boolean[]> frames;
        public final float landingX, landingY;
        public final int holdFrames;

        JumpPlan(List<boolean[]> frames, float x, float y, int hold) {
            this.frames = frames;
            landingX = x;
            landingY = y;
            holdFrames = hold;
        }
    }

    // These objects are stored on the blackboard; the typed references avoid repeated casts.
    private final Map<Long, Integer> terrain = new HashMap<>();
    private final Map<Long, Integer> ignoredUntil = new HashMap<>();
    private final EnumMap<Goal, JumpPlan> plans = new EnumMap<>(Goal.class);
    private final Blackboard blackboard;
    private int offsetX, offsetY;
    // Current game-state observations are refreshed each frame, not persistent task memory.
    public MarioForwardModel model;
    public MarioTimer timer;
    public float x, y, vx, vy;
    private long planningDeadline;
    private boolean navigationSearched, backwardSearched;

    public MarioTaskSupport() {
        this(new Blackboard());
    }

    public MarioTaskSupport(Blackboard blackboard) {
        this.blackboard = blackboard;
        blackboard.put("terrain", terrain);
        blackboard.put("ignoredTargets", ignoredUntil);
        blackboard.put("jumpPlans", plans);
        blackboard.put("tick", 0);
        blackboard.put("facing", 1);
        blackboard.put("activeTask", "");
        blackboard.put("enemy", null);
        blackboard.put("reward", null);
        blackboard.put("coin", null);
        blackboard.put("blockedGap", null);
        blackboard.put("retreatTarget", null);
    }

    public Blackboard getBlackboard() { return blackboard; }

    private int tick() { return (Integer) blackboard.get("tick"); }

    public void update(MarioForwardModel newModel, MarioTimer newTimer) {
        model = newModel;
        timer = newTimer;
        blackboard.put("tick", tick() + 1);
        float[] pos = model.getMarioFloatPos();
        float[] velocity = model.getMarioFloatVelocity();
        x = pos[0]; y = pos[1]; vx = velocity[0]; vy = velocity[1];
        offsetX = (int) (x / 16) - model.obsGridWidth / 2;
        offsetY = (int) (y / 16) - model.obsGridHeight / 2;
        int[][] scene = model.getMarioSceneObservation();
        int levelWidth = (int) model.getLevelFloatDimensions()[0] / 16;
        int levelHeight = (int) model.getLevelFloatDimensions()[1] / 16;
        for (int ox = 0; ox < scene.length; ox++) {
            for (int oy = 0; oy < scene[ox].length; oy++) {
                int tx = ox + offsetX, ty = oy + offsetY;
                if (tx >= 0 && tx < levelWidth && ty >= 0 && ty < levelHeight) {
                    terrain.put(key(tx, ty), scene[ox][oy]);
                }
            }
        }
        plans.clear();
        navigationSearched = false;
        backwardSearched = false;
        Target blocked = (Target) blackboard.get("blockedGap");
        if (blocked != null && model.isMarioOnGround()
                && (y < blocked.y - 12 || x > blocked.x + 12 || Math.abs(y - blocked.y) > 32)) {
            blackboard.put("blockedGap", null);
        }
        // Leave time for tree traversal and action generation within the 40 ms budget.
        planningDeadline = System.nanoTime() + Math.min(24, Math.max(0,
                timer.getRemainingTime() - 5)) * 1_000_000L;
        blackboard.put("enemy", nearestEnemy());
    }

    private static long key(int tx, int ty) {
        return ((long) tx << 32) ^ (ty & 0xffffffffL);
    }

    public int tile(int tx, int ty) {
        return terrain.getOrDefault(key(tx, ty), MarioForwardModel.OBS_UNDEF);
    }

    public static boolean solid(int tile) {
        return tile == MarioForwardModel.OBS_SOLID || tile == MarioForwardModel.OBS_BRICK
                || tile == MarioForwardModel.OBS_QUESTION_BLOCK || tile == MarioForwardModel.OBS_PIPE
                || tile == MarioForwardModel.OBS_CANNON;
    }

    public static boolean support(int tile) {
        return solid(tile) || tile == MarioForwardModel.OBS_PLATFORM;
    }

    public boolean groundNear(float px, float feetY, int drop) {
        int tx = (int) Math.floor(px / 16);
        int first = (int) Math.floor((feetY + 1) / 16);
        for (int ty = first; ty <= (int) Math.floor((feetY + drop) / 16); ty++) {
            if (support(tile(tx, ty))) return true;
        }
        return false;
    }

    /** A ledge within braking distance, including a large drop to a lower platform. */
    public boolean holeAhead() {
        if (!model.isMarioOnGround()) return false;
        Target blocked = (Target) blackboard.get("blockedGap");
        // Keep recovering from the same blocked route after backing out of the sensor radius.
        if (blocked != null && x > blocked.x - 160 && x < blocked.x + 12
                && Math.abs(y - blocked.y) < 16) return true;
        Target enemy = (Target) blackboard.get("enemy");
        // If an enemy is already on this ledge, deal with it before retreating into it.
        if (enemy != null && enemy.x - x < 30 && groundNear(x + 12, y, 18)) return false;
        float look = Math.max(40, Math.max(0, vx) * 3 + 8);
        for (float dx = 8; dx <= look; dx += 8) {
            if (!groundNear(x + dx, y, 18) && !wallAt(x + dx)) return true;
        }
        return false;
    }

    public float gapStart() {
        for (float dx = 8; dx <= 64; dx += 4) {
            if (!groundNear(x + dx, y, 18) && !wallAt(x + dx)) return x + dx;
        }
        return x + 16;
    }

    private boolean wallAt(float px) {
        int tx = (int) Math.floor(px / 16);
        return solid(tile(tx, (int) ((y - 4) / 16)))
                || solid(tile(tx, (int) ((y - bodyHeight() + 3) / 16)));
    }

    public boolean obstacleAhead() {
        if (!model.isMarioOnGround()) return false;
        float look = Math.max(18, Math.max(0, vx) * 3 + 8);
        for (float dx = 6; dx <= look; dx += 4) {
            if (wallAt(x + dx)) return true;
        }
        return false;
    }

    public float obstacleRise() {
        int feetRow = (int) ((y - 4) / 16);
        for (int tx = (int) ((x + 6) / 16); tx <= (int) ((x + 50) / 16); tx++) {
            if (!solid(tile(tx, feetRow))) continue;
            int top = feetRow;
            for (int row = feetRow - 1; row >= 0 && solid(tile(tx, row)); row--) top = row;
            return y - top * 16;
        }
        return 0;
    }

    public int bodyHeight() { return model.getMarioMode() == 0 ? 12 : 24; }

    private Target nearestEnemy() {
        float[] enemies = model.getEnemiesFloatPos();
        Target nearest = null;
        for (int i = 0; i < enemies.length; i += 3) {
            float dx = enemies[i + 1] - x, dy = enemies[i + 2] - y;
            if (dx >= -6 && dx <= Math.max(72, vx * 7 + 20) && Math.abs(dy) < 48
                    && (nearest == null || enemies[i + 1] < nearest.x)) {
                nearest = new Target(enemies[i + 1], enemies[i + 2], (int) enemies[i]);
            }
        }
        return nearest;
    }

    public boolean stompable() {
        Target enemy = (Target) blackboard.get("enemy");
        return enemy != null && enemy.type != SpriteType.SPIKY.getValue()
                && enemy.type != SpriteType.SPIKY_WINGED.getValue()
                && enemy.type != SpriteType.ENEMY_FLOWER.getValue();
    }

    public boolean canFireball() {
        Target enemy = (Target) blackboard.get("enemy");
        return model.getMarioMode() == 2 && enemy != null && enemy.x > x
                && enemy.x - x < 120 && Math.abs(enemy.y - y) < 25
                && enemy.type != SpriteType.SPIKY.getValue()
                && enemy.type != SpriteType.SPIKY_WINGED.getValue()
                && enemy.type != SpriteType.BULLET_BILL.getValue();
    }

    public Target findReward() {
        if (!model.isMarioOnGround() || blackboard.get("enemy") != null || holeAhead()) return null;
        Target best = null;
        for (int tx = (int) (x / 16) - 1; tx <= (int) (x / 16) + 4; tx++) {
            for (int ty = (int) ((y - bodyHeight() - 48) / 16);
                    ty <= (int) ((y - bodyHeight() - 1) / 16); ty++) {
                int t = tile(tx, ty);
                // Reward hunting is limited to question-mark boxes, not ordinary bricks.
                if (t != MarioForwardModel.OBS_QUESTION_BLOCK) continue;
                Target target = new Target(tx * 16 + 8, ty * 16 + 16, t);
                if (ignored(target) || !groundNear(target.x, y, 18)) continue;
                if (best == null || Math.abs(target.x - x) < Math.abs(best.x - x)) best = target;
            }
        }
        blackboard.put("reward", best);
        return best;
    }

    public Target findCoin() {
        if (!model.isMarioOnGround() || blackboard.get("enemy") != null) return null;
        Target best = null;
        for (int tx = (int) (x / 16); tx <= (int) (x / 16) + 5; tx++) {
            for (int ty = (int) ((y - 60) / 16); ty <= (int) ((y + 10) / 16); ty++) {
                if (tile(tx, ty) != MarioForwardModel.OBS_COIN) continue;
                Target target = new Target(tx * 16 + 8, ty * 16 + 8, MarioForwardModel.OBS_COIN);
                if (ignored(target)) continue;
                if (best == null || target.x < best.x) best = target;
            }
        }
        blackboard.put("coin", best);
        return best;
    }

    public void ignore(Target target) {
        if (target != null) ignoredUntil.put(key((int) (target.x / 16), (int) (target.y / 16)), tick() + 90);
    }

    private boolean ignored(Target target) {
        return ignoredUntil.getOrDefault(key((int) (target.x / 16), (int) (target.y / 16)), 0) > tick();
    }

    public static boolean[] buttons(int direction, boolean speed, boolean jump) {
        boolean[] buttons = new boolean[MarioActions.numberOfActions()];
        buttons[MarioActions.RIGHT.getValue()] = direction > 0;
        buttons[MarioActions.LEFT.getValue()] = direction < 0;
        buttons[MarioActions.SPEED.getValue()] = speed;
        buttons[MarioActions.JUMP.getValue()] = jump;
        return buttons;
    }

    public void move(boolean[] actions, int direction, boolean speed, boolean jump) {
        boolean[] next = buttons(direction, speed, jump);
        System.arraycopy(next, 0, actions, 0, next.length);
        if (direction != 0) blackboard.put("facing", direction);
    }

    public void brake(boolean[] actions) {
        move(actions, Math.abs(vx) > 0.8f ? (vx > 0 ? -1 : 1) : 0, true, false);
    }

    /** Only retreat where the next few frames have nearby supporting terrain. */
    public void retreat(boolean[] actions) {
        boolean enemyBehind = false;
        float[] enemies = model.getEnemiesFloatPos();
        for (int i = 0; i < enemies.length; i += 3) {
            float dx = enemies[i + 1] - x;
            if (dx < 0 && dx > -35 && Math.abs(enemies[i + 2] - y) < 30) enemyBehind = true;
        }
        if (!enemyBehind && groundNear(x - 18, y, 18) && !wallAt(x - 10)) move(actions, -1, vx > 1, false);
        else brake(actions);
    }

    public JumpPlan plan(Goal goal) {
        if (plans.containsKey(goal) && (plans.get(goal) != null || goal != Goal.PLATFORM || backwardSearched)) {
            return plans.get(goal);
        }
        JumpPlan result;
        if (goal == Goal.PLATFORM && navigationSearched) {
            result = plans.get(goal); // HOLE search already evaluated forward platform landings.
        } else {
            long fullDeadline = planningDeadline;
            if (goal == Goal.HOLE) {
                // Reserve time for the existing platform branch to consider a backward route.
                planningDeadline = Math.min(planningDeadline, System.nanoTime() + 20_000_000L);
            }
            result = search(goal);
            planningDeadline = fullDeadline;
            if (goal == Goal.HOLE || goal == Goal.PLATFORM) navigationSearched = true;
        }
        if (goal == Goal.PLATFORM && result == null && !backwardSearched) {
            backwardSearched = true;
            result = searchHigherPlatformBehind();
        }
        plans.put(goal, result);
        return result;
    }

    /** Existing JumpToPlatform action can use a higher platform behind as a stepping stone. */
    private JumpPlan searchHigherPlatformBehind() {
        if (!model.mayMarioJump()) return null;
        JumpPlan best = null;
        double bestScore = -Double.MAX_VALUE;
        int initialMode = model.getMarioMode();
        for (int tx = (int) (x / 16); tx >= Math.max(0, (int) (x / 16) - 8); tx--) {
            for (int ty = (int) ((y - 12) / 16); ty >= Math.max(0, (int) ((y - 66) / 16)); ty--) {
                if (tile(tx, ty) != MarioForwardModel.OBS_PLATFORM) continue;
                float targetX = tx * 16 + 8;
                for (int hold : new int[]{8, 6, 4}) {
                    for (int variant = 0; variant < 2; variant++) {
                        if (System.nanoTime() >= planningDeadline) return best;
                        MarioForwardModel sim = model.clone();
                        List<boolean[]> frames = new ArrayList<>();
                        boolean airborne = false;
                        for (int step = 0; step < 36; step++) {
                            if (timer.getRemainingTime() <= 3 || System.nanoTime() >= planningDeadline) return best;
                            float sx = sim.getMarioFloatPos()[0], sv = sim.getMarioFloatVelocity()[0];
                            float error = targetX - sx;
                            int direction = Math.abs(error) < 3 ? 0 : (error > 0 ? 1 : -1);
                            if (Math.abs(error) < Math.abs(sv) * 2.5 + 4) {
                                direction = Math.abs(sv) < 0.8 ? 0 : (sv > 0 ? -1 : 1);
                            }
                            boolean[] next = buttons(direction, variant == 0, step < hold);
                            frames.add(next);
                            sim.advance(next);
                            if (sim.getGameStatus() != GameStatus.RUNNING || sim.getMarioMode() < initialMode) break;
                            if (!sim.isMarioOnGround()) airborne = true;
                            if (!airborne || !sim.isMarioOnGround()) continue;
                            float[] landing = sim.getMarioFloatPos();
                            int tile = observedTile(sim, (int) (landing[0] / 16), (int) ((landing[1] + 1) / 16));
                            if (tile == MarioForwardModel.OBS_PLATFORM && landing[1] < y - 12
                                    && landing[0] < x + 8 && stableLanding(sim, initialMode)) {
                                double score = (y - landing[1]) * 3 - Math.abs(x - landing[0]) * 0.5
                                        + sim.getKillsTotal() * 30;
                                if (score > bestScore) {
                                    bestScore = score;
                                    best = new JumpPlan(frames, landing[0], landing[1], hold);
                                }
                            }
                            break;
                        }
                    }
                }
            }
        }
        return best;
    }

    private static boolean stableLanding(MarioForwardModel sim, int initialMode) {
        MarioForwardModel stopped = sim.clone();
        for (int step = 0; step < 4; step++) {
            float velocity = stopped.getMarioFloatVelocity()[0];
            stopped.advance(buttons(Math.abs(velocity) < 0.8 ? 0 : (velocity > 0 ? -1 : 1), true, false));
            if (!stopped.isMarioOnGround() || stopped.getGameStatus() != GameStatus.RUNNING
                    || stopped.getMarioMode() < initialMode) return false;
        }
        return true;
    }

    private JumpPlan search(Goal goal) {
        if (!model.mayMarioJump()) return null;
        float startX = x, startY = y;
        float clearX = (goal == Goal.HOLE || goal == Goal.PLATFORM) ? gapStart() + 6 : x + 10;
        Target target = (Target) blackboard.get(goal == Goal.COIN ? "coin" : goal == Goal.BLOCK ? "reward" : "enemy");
        JumpPlan best = null;
        double bestScore = -Double.MAX_VALUE;
        double alternateScore = -Double.MAX_VALUE;
        int initialMode = model.getMarioMode();
        float requiredRise = goal == Goal.OBSTACLE ? obstacleRise() : 0;
        int preferredHold = requiredRise < 24 ? 1 : requiredRise < 54 ? 4
                : requiredRise < 63 ? 6 : 8;
        List<Float> landingTargets = new ArrayList<>();
        if (goal == Goal.HOLE || goal == Goal.PLATFORM || goal == Goal.OBSTACLE
                || goal == Goal.STOMP || goal == Goal.EVADE) {
            for (int tx = (int) (x / 16); tx <= (int) (x / 16) + 11; tx++) {
                for (int ty = (int) ((y - 66) / 16); ty <= (int) ((y + 100) / 16); ty++) {
                    if (support(tile(tx, ty)) && !support(tile(tx, ty - 1))
                            && (tx * 16 + 8 > clearX || goal == Goal.STOMP)) {
                        float candidate = tx * 16 + 8;
                        if (landingTargets.isEmpty() || candidate - landingTargets.get(landingTargets.size() - 1) >= 24) {
                            landingTargets.add(candidate);
                        }
                        break;
                    }
                }
            }
        }
        // Short, medium and held jumps; different horizontal speeds avoid overshooting.
        int[] holds = {4, 8, 1, 6};
        for (int hold : holds) {
            int patterns = 5 + landingTargets.size();
            for (int candidate = 0; candidate < patterns * 3; candidate++) {
                int variant = candidate % patterns;
                int takeoffDelay = (candidate / patterns) * 3;
                if (System.nanoTime() >= planningDeadline) return best;
                MarioForwardModel sim = model.clone();
                List<boolean[]> frames = new ArrayList<>();
                boolean airborne = false, touchedTarget = false;
                int oldCoins = sim.getNumCollectedCoins(), oldStomps = sim.getKillsByStomp();
                for (int step = 0; step < 44; step++) {
                    if (timer.getRemainingTime() <= 3 || System.nanoTime() >= planningDeadline) break;
                    float[] pos = sim.getMarioFloatPos();
                    float velocity = sim.getMarioFloatVelocity()[0];
                    int direction = 1;
                    boolean speed = variant != 1;
                    if (goal == Goal.COIN || goal == Goal.BLOCK) {
                        if (target == null) break;
                        float error = target.x - pos[0];
                        direction = Math.abs(error) < 4 ? 0 : (error > 0 ? 1 : -1);
                        if (Math.abs(error) < Math.abs(velocity) * 2 + 5) {
                            direction = Math.abs(velocity) > 1 ? (velocity > 0 ? -1 : 1) : 0;
                        }
                        speed = false;
                    } else if (variant >= 5) {
                        float error = landingTargets.get(variant - 5) - pos[0];
                        direction = error > 0 ? 1 : -1;
                        speed = true;
                        if (Math.abs(error) < Math.abs(velocity) * 3 + 5) {
                            direction = Math.abs(velocity) > 0.8 ? (velocity > 0 ? -1 : 1) : 0;
                        }
                    } else if (variant >= 2 && step > (variant - 2) * 4 + 3) {
                        direction = velocity > 1 ? -1 : 0;
                        speed = false;
                    }
                    boolean[] buttons = buttons(direction, speed,
                            step >= takeoffDelay && step < takeoffDelay + hold);
                    frames.add(buttons);
                    sim.advance(buttons);
                    pos = sim.getMarioFloatPos();
                    if (sim.getGameStatus() == GameStatus.WIN) return new JumpPlan(frames, pos[0], pos[1], hold);
                    if (sim.getGameStatus() != GameStatus.RUNNING || sim.getMarioMode() < initialMode) break;
                    if (!sim.isMarioOnGround()) airborne = true;
                    if (target != null && Math.abs(pos[0] - target.x) < 13
                            && Math.abs(pos[1] - target.y) < 32) touchedTarget = true;
                    if (goal == Goal.BLOCK && target != null
                            && observedTile(sim, (int) (target.x / 16), (int) ((target.y - 1) / 16))
                                    != target.type) touchedTarget = true;
                    if (!airborne || !sim.isMarioOnGround()) continue;
                    int landingTile = observedTile(sim, (int) (pos[0] / 16), (int) ((pos[1] + 1) / 16));
                    boolean platform = landingTile == MarioForwardModel.OBS_PLATFORM;
                    boolean valid = pos[0] > clearX;
                    switch (goal) {
                        case HOLE: break; // Cache platform landings for the next selector option too.
                        case PLATFORM: break;
                        case STOMP: valid &= sim.getKillsByStomp() > oldStomps; break;
                        case EVADE: valid &= target != null && pos[0] > target.x + 18; break;
                        case COIN: valid = sim.getNumCollectedCoins() > oldCoins; break;
                        case BLOCK: valid = touchedTarget; break;
                        default: break;
                    }
                    if (valid && support(landingTile)) {
                        // Landing at speed on the last few pixels is not a safe stopping point.
                        if (!stableLanding(sim, initialMode)) break;
                        double score = (pos[0] - startX) + (startY - pos[1]) * 0.6
                                + (sim.getNumCollectedCoins() - oldCoins) * 24
                                + (sim.getKillsTotal() - model.getKillsTotal()) * 30 - hold * 0.1;
                        if (goal == Goal.OBSTACLE) score -= Math.abs(hold - preferredHold) * 30;
                        // A landing needs room to stand, rather than the edge of a tile.
                        if (!support(observedTile(sim, (int) ((pos[0] + 10) / 16),
                                (int) ((pos[1] + 1) / 16)))) score -= 35;
                        boolean alternate = (goal == Goal.HOLE && platform)
                                || (goal == Goal.PLATFORM && !platform);
                        if (alternate && score > alternateScore) {
                            alternateScore = score;
                            plans.put(goal == Goal.HOLE ? Goal.PLATFORM : Goal.HOLE,
                                    new JumpPlan(frames, pos[0], pos[1], hold));
                        } else if (!alternate && score > bestScore) {
                            bestScore = score;
                            best = new JumpPlan(frames, pos[0], pos[1], hold);
                        }
                    }
                    break;
                }
            }
        }
        return best;
    }

    private static int observedTile(MarioForwardModel sim, int tx, int ty) {
        float[] pos = sim.getMarioFloatPos();
        int ox = tx - (int) (pos[0] / 16) + sim.obsGridWidth / 2;
        int oy = ty - (int) (pos[1] / 16) + sim.obsGridHeight / 2;
        int[][] scene = sim.getMarioSceneObservation();
        if (ox < 0 || oy < 0 || ox >= scene.length || oy >= scene[ox].length) {
            return MarioForwardModel.OBS_UNDEF;
        }
        return scene[ox][oy];
    }
}
