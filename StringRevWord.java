class reverseEachWord{
    public static String ReverseEachWord(String str){
        String temp = ""; 
        String result="";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) != ' '){
                temp = str.charAt(i)+temp;
            }
            if(str.charAt(i)==' '|| i==str.length()-1){
                result = temp+" "+ result;
                temp=" ";
            }
        }
        return result;
    }
}

public class StringRevWord {
    public static void main(String[] args) {
        String str="Hello Java";
        System.out.println(reverseEachWord.ReverseEachWord(str));
    }
    

}
