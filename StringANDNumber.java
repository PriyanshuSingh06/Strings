class StringANDNumbers {
    public static String Different(String str){
        String temp="", result="";
        str = str.toLowerCase();
        char[] s = str.toCharArray();
        for(int i=0;i<s.length-1;i++){
            if(s[i]>='0' && s[i]<='9'){
                temp = temp+s[i];
            }
            if(s[i]>='a' && s[i]<='z'){
                result = result+s[i];
            }
            
        }
        return result+" "+temp;

    }


}
public class StringANDNumber {
    public static void main(String[] args){
        String str = "abc123def456";
        System.out.println(StringANDNumbers.Different(str));
    }
}
