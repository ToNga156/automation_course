package core;

import java.util.HashMap;
import java.util.Map;

public class ShareValueManager {
    private static final ThreadLocal<Map<String, String>> sharedData = ThreadLocal.withInitial(HashMap::new);

    public static void setValue(String key, String value) {
        sharedData.get().put(key, value);
    }

    public static String getValue(String key) {
        return sharedData.get().get(key);
    }

    public static void clear() {
        sharedData.get().clear();
    }
}