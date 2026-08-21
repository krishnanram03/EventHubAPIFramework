package api.Utils;

import java.util.HashMap;
import java.util.Map;

public class TestDataStore {
	 // Common keys - add more here as your suite grows
    public static final String TOKEN       = "token";
    public static final String EVENT_ID    = "eventId";
    public static final String BOOKING_ID  = "bookingId";
    public static final String BOOKING_REF = "bookingRef";
 
    private static final ThreadLocal<Map<String, Object>> store =
            ThreadLocal.withInitial(HashMap::new);
 
    private TestDataStore() {}
 
    public static void set(String key, Object value) {
        store.get().put(key, value);
    }
 
    @SuppressWarnings("unchecked")
    public static <T> T get(String key) {
        return (T) store.get().get(key);
    }
 
    public static boolean has(String key) {
        return store.get().get(key) != null;
    }
 
    public static void clear() {
        store.remove();
    }	
}
