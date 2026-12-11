package agents.calebLiang;

import agents.calebLiang.Tasks.*;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class BehaviorTreeParser {
    public static Task parse(String xmlPath) {
        return parse(Path.of(xmlPath));
    }

    public static Task parse(Path xmlPath) {
        return parse(xmlPath, new MarioTaskSupport());
    }

    public static Task parse(Path xmlPath, MarioTaskSupport support) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
            factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");

            Document document;
            try (InputStream input = Files.newInputStream(xmlPath)) {
                document = factory.newDocumentBuilder().parse(input);
            }
            return parseTask(document.getDocumentElement(), support);
        } catch (Exception e) {
            throw new IllegalStateException("Unable to parse BT: " + xmlPath.toAbsolutePath(), e);
        }
    }

    private static Task parseTask(Element element, MarioTaskSupport support) {
        switch (element.getTagName()) {
            case "sequence":
                return new Sequence(parseChildren(element, support));
            case "selector":
                return new Selector(parseChildren(element, support));
            case "condition":
                return parseCondition(element.getTextContent().trim(), support);
            case "action":
                return parseAction(element.getTextContent().trim(), support);
            default:
                throw new IllegalArgumentException("Unknown BT Task: " + element.getTagName());
        }
    }

    private static Task parseAction(String actionName, MarioTaskSupport support) {
        switch (actionName) {
            case "RunRight":
                return new RunRight(support);
            case "RunLeft": return new RunLeft(support);
            case "JumpOverHole": return new JumpOverHole(support);
            case "JumpToPlatform": return new JumpToPlatform(support);
            case "Fireball": return new Fireball(support);
            case "StompEnemy": return new StompEnemy(support);
            case "JumpOverEnemy": return new JumpOverEnemy(support);
            case "JumpObstacle": return new JumpObstacle(support);
            case "HitRewardBox": return new HitRewardBox(support);
            case "MoveToCoin": return new MoveToCoin(support);
            default:
                throw new IllegalArgumentException("Unknown BT Action: " + actionName);
        }
    }

    private static Task parseCondition(String conditionName, MarioTaskSupport support) {
        switch (conditionName) {
            case "HoleAhead": return new HoleAhead(support);
            case "CanJumpOverHole": return new CanJumpOverHole(support);
            case "CanJumpToPlatform": return new CanJumpToPlatform(support);
            case "EnemyAhead": return new EnemyAhead(support);
            case "CanFireball": return new CanFireball(support);
            case "CanStompEnemy": return new CanStompEnemy(support);
            case "CanJumpOverEnemy": return new CanJumpOverEnemy(support);
            case "ObstacleAhead": return new ObstacleAhead(support);
            case "RewardBoxClaimable": return new RewardBoxClaimable(support);
            case "CoinReachable": return new CoinReachable(support);
            default: throw new IllegalArgumentException("Unknown BT Condition: " + conditionName);
        }
    }

    private static List<Task> parseChildren(Element parent, MarioTaskSupport support) {
        List<Task> children = new ArrayList<>();
        NodeList nodes = parent.getChildNodes();

        for (int i = 0; i < nodes.getLength(); i++) {
            Node node = nodes.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                children.add(parseTask((Element) node, support));
            }
        }
        if (children.isEmpty()) throw new IllegalArgumentException("Empty composite: " + parent.getTagName());
        return children;
    }
}
