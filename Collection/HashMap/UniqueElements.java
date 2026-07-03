import java.util.*;
class UniqueElements{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : arr) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        Integer singleUnique = null;
        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() == 1) {
                singleUnique = entry.getKey();
                break;
            }
        }

        if (singleUnique != null) {
            System.out.println("The only non-repetitive element is: " + singleUnique);
        } else {
            System.out.println("No non-repetitive element found.");
        }
    }
}