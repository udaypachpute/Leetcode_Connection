
import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        // Find the two largest absolute values
        long first = 0;
        long second = 0;

        for (int num : nums) {
            long value = Math.abs((long) num);

            if (value >= first) {
                second = first;
                first = value;
            } else if (value > second) {
                second = value;
            }
        }

        // Strategy 1: Use the replacement value with two elements
        long ans = 100000L * first * second;

        // Strategy 2: Keep the original three elements,
        // if an element outside the selected triple can be replaced,
        // or an element can be replaced with its own value.
        boolean canKeepOriginalTriple = n >= 4;

        for (int num : nums) {
            if (num >= -100000 && num <= 100000) {
                canKeepOriginalTriple = true;
                break;
            }
        }

        if (canKeepOriginalTriple) {
            int[] arr = nums.clone();
            Arrays.sort(arr);

            long option1 = (long) arr[n - 1] * arr[n - 2] * arr[n - 3];

            long option2 = (long) arr[0] * arr[1] * arr[n - 1];

            ans = Math.max(ans, Math.max(option1, option2));
        }

        return ans;
    }
}
