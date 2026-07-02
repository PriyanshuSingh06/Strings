import java.util.TreeMap;

class Count {

    public static TreeMap<Character, Integer> countString(String s) {

        TreeMap<Character, Integer> map = new TreeMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        return map;
    }
}

class FrequentElementUsingHashMap {

    public static void main(String[] args) {

        String s = "programming";

        TreeMap<Character, Integer> result = Count.countString(s);

        for (Character key : result.keySet()) {
            System.out.println(key + " : " + result.get(key));
        }
    }
}