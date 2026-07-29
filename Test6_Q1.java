
public class Test6_Q1 {

    public static void main(String[] args) {
        int[] arr = {3, 5, 3, 7, 9, 7, 3, 1};
        int n = arr.length;

        System.out.println("Unique elements in the array:");
        for (int i = 0; i < n; i++) {
            boolean isUnique = true;
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
