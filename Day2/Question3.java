import java.util.*;

public class Question3 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        int k = 4;

        rotate(arr, k);

        System.out.println("Rotated Array: " + Arrays.toString(arr));
    }

    public static void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    static void reverse(int[] arr, int l, int r) {
        while (l < r) {
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }
}