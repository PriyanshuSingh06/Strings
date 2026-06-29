 class Biggest{
    public static String BiggestWord(String str){
        String temp="";
        String result ="";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=' '){
                temp = temp+str.charAt(i);
            }
            if(str.charAt(i)==' '||i==str.length()-1){
                if(temp.length()>result.length()){
                    result = temp;
                }
                temp="";
            }
        }
        return result;
    }
}

public class BiggestWordINSen {
    public static void main(String[] args){
        String str = "My Name is Priyanshu";
        System.out.println(Biggest.BiggestWord(str));
    }
}
