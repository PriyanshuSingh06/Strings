class PreserveSpace {

    public static String preserve(String s) {

        char[] result = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                result[i] = ' ';
            }
        }

        int j = s.length() - 1;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) != ' ') {

                while (s.charAt(j) == ' ') {
                    j--;
                }

                result[i] = s.charAt(j);
                j--;
            }
        }

        return new String(result);
    }
}

public class ReverseWithSpacePreserved {

    public static void main(String[] args) {

        String s = "abc de fgh";

        System.out.println("Original String : " + s);
        System.out.println("Reversed String : " + PreserveSpace.preserve(s));
    }
}