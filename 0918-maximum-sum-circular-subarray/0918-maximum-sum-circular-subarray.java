
class Solution {
    public int maxSubarraySumCircular(int[] nums) {
      int totalsum = 0;
      int currmax=0;
      int max = nums[0];
      int min = nums[0];
      int currmin =0;
      for(int num : nums){
        currmax = Math.max(num,currmax+num);
        max = Math.max(currmax,max);
        currmin=Math.min(num,currmin+num);
        min = Math.min(currmin,min);
        totalsum = totalsum+num;

      }
      if(max<0){
        return max;
      }
      return Math.max(max,totalsum-min);

    }
}
