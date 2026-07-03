import java.util.*;
public class  MinimumSubArray{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int a = sc.nextInt();
        int[] arr = new int[a];
        for(int i=0; i<a; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the target sum: ");
        int t = sc.nextInt();
        int sum = 0;
        int i=0, j=0;
        while(j<arr.length){
            sum += arr[j];
            if(sum < t){
                j++;
            }
            else if(sum == t){
                System.out.println("The minimum length of the subarray is: " + (j-i+1));
                return;
            }
            else{
                while(sum > t){
                    sum -= arr[i];
                    i++;
                }
                if(sum == t){
                    System.out.println("The minimum length of the subarray is: " + (j-i+1));
                    return;
                }
                j++;
            }
            
        }
    }
}