class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;

        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] ans = new int[n];

        // Prefix product
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = nums[i] * prefix[i - 1];
        }

        // Suffix product
        suffix[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = nums[i] * suffix[i + 1];
        }

        // Build answer
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                ans[i] = suffix[1];
            } else if (i == n - 1) {
                ans[i] = prefix[n - 2];
            } else {
                ans[i] = prefix[i - 1] * suffix[i + 1];
            }
        }

        return ans;
    }
}