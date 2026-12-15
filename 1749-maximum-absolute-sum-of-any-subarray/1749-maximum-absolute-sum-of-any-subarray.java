class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int sum = 0;
        int maxsum = 0;

        for(int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            maxsum = Math.max(sum, maxsum);

            if(sum < 0) {
                sum = 0;
            }
        }

        int min = 0;
        int minSum = 0;

        for(int i = 0; i < nums.length; i++) {
            min = min + nums[i];
            minSum = Math.min(minSum, min);

            if(min > 0) {
                min = 0;
            }
        }

        return Math.max(maxsum, Math.abs(minSum));
    }
}