package agents.calebLiang;

import java.util.HashMap;
import java.util.Map;

/** Shared task memory, following the put/get blackboard from the class slides. */
public class Blackboard {
    protected final Map<String, Object> store = new HashMap<>();

    public void put(String key, Object value) {
        store.put(key, value);
    }

    /** Returns null if no value has been stored under this key. */
    public Object get(String key) {
        return store.get(key);
    }
}
