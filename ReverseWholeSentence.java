class WholeSentence{
    public static String ReverseSentence(String str){
        String temp="";
        String result="";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=' '){
                temp = temp+ str.charAt(i);
            }
            if(str.charAt(i)==' '|| i==str.length()-1){
                result = temp + " " +result;
                temp="";
            }
        }
        return result.strip();
    }
}

public class ReverseWholeSentence {
    public static void main(String[] args){
        String str = "My Name is Priyanshu";
        System.out.println(WholeSentence.ReverseSentence(str));
    }
}
