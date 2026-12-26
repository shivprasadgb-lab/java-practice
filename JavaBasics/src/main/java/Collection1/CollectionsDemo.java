package Collection1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsDemo {

    public static void main(String[] args) {

        // ---------- LIST: ordered, duplicates allowed ----------
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(2);                       // duplicate is kept
        list.add(3);
        list.add(3);
        list.add(3);
        System.out.println("List: " + list);               // [1, 2, 2, 3, 3, 3]
        System.out.println("List size: " + list.size());   // 6
        System.out.println("First element: " + list.get(0)); // 1 (access by index)

        // ---------- SET: unique values only ----------
        Set<Integer> set = new HashSet<>();
        for (int n : list) {
            boolean added = set.add(n);    // true if new, false if duplicate
            System.out.println(n + " added? " + added);
        }
        System.out.println("Set: " + set);               // [1, 2, 3]
        System.out.println("Set size: " + set.size());   // 3
        // set.get(0) does not exist, because a Set has no index

        // ---------- MAP: key-value pairs, keys are unique ----------
        // Example 1: user data (key = field name, value = data)
        Map<String, String> user = new HashMap<>();
        user.put("username", "shiv");
        user.put("password", "test123");
        user.put("city", "Pune");
        user.put("city", "Mumbai");        // same key, so the old value is replaced
        System.out.println("Map: " + user);
        System.out.println("username = " + user.get("username"));  // shiv
        System.out.println("email = " + user.get("email"));        // null (missing key)
        System.out.println("Has password? " + user.containsKey("password")); // true

        for (Map.Entry<String, String> e : user.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }

        // Example 2: word count (key = word, value = how many times)
        String text = "java is fun and java is easy";
        Map<String, Integer> wordCount = new HashMap<>();
        for (String w : text.split(" ")) {
            if (wordCount.containsKey(w)) {
                wordCount.put(w, wordCount.get(w) + 1);   // seen before: add 1
            } else {
                wordCount.put(w, 1);                      // first time
            }
        }
        System.out.println("Word count: " + wordCount);
    }
}