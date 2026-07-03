
public class StringException {
    public static void main(String[] args) {
        String str = null;
        try {
            System.out.println(str.length());
        } 
        catch (NullPointerException e) 
        {
            System.out.println("Error: Null pointer exception occurred."+ "\n" +e.getMessage());
            e.printStackTrace();
        }
    }    
}
