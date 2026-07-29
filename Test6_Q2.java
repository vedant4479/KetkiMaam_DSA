
public class Test6_Q2 {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int n = arr.length;

        int[] result = new int[n];
        int left = 0;
        int right = n - 1;
        boolean flag = true;

        for (int i = 0; i < n; i++) {
            if (flag) {
                result[i] = arr[right--];
            } else {
                result[i] = arr[left++];
            }
            flag = !flag;
        }

        System.out.println("Rearranged array in maximum minimum form:");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
