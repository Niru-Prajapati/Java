import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        
        Hashtable<String, Integer> scores = new Hashtable();
        scores.put("key1", 95);
        scores.put("key2", 87);
        int keyone=scores.get("key1");
        System.out.println(keyone);
    }
}
