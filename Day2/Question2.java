import java.util.*;

public class Question2 {
    public static void main(String[] args) {
        int[] arr = {-1, 2, -3, 4, -1, 2, 3  , -5, 4};

        int result = maxSubArray(arr);

        System.out.println("Maximum Subarray Sum: " + result);
    }

    public static int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = 0;

        for (int num : nums) {
            if (currentSum < 0) currentSum = 0;
            currentSum += num;
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}