public class Palindrome_String {
    public static void main(String[] args){
        // String a = "madam";
        StringBuilder a = new StringBuilder("madam");
        if(a.equals(a.reverse())){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
        System.out.println(a.capacity());
    }
}
