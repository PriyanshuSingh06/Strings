class Compress {

    public static String CountFreq(String str) {

        String result = "";
        char current = str.charAt(0);
        int count = 1;

        for (int i = 1; i < str.length(); i++) {

            if (str.charAt(i) == current) {
                count++;
            } else {
                result = result + current + count;
                current = str.charAt(i);
                count = 1;
            }
        }

        result = result + current + count;

        return result;
    }
}

public class StringCompress {

    public static void main(String[] args) {

        String str = "aaaabbbccdddcccc";
        System.out.println(Compress.CountFreq(str));

    }
}