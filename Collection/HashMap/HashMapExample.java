import java.util.*;
class HashMapExample{
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Alice", 30);
        map.put("Bob", 25);
        map.put("Charlie", 35);

        System.out.println("Age of Alice: " + map.get("Alice"));
        System.out.println("Age of Bob: " + map.get("Bob"));
        System.out.println("Age of Charlie: " + map.get("Charlie"));

        if (map.containsKey("Alice")) {
            System.out.println("Alice is in the map.");
        }

        map.remove("Bob");
        System.out.println("After removing Bob, age of Bob: " + map.get("Bob")); // This will print null
    }
}