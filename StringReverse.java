public class StringReverse {
    public static void main(String[] args){
        String a = "hello World";
        String rev = "";
        for(int i=0;i<a.length();i++){
            rev = a.charAt(i)+rev;
        }
        System.out.println(rev);
    }
    
}
