class Solution {
    public void rotate(int[] nums, int k) {
    ArrayList<Integer> list = new ArrayList<>();
     k = k % nums.length;
    int n = nums.length;
    for(int i=n-k;i<nums.length;i++){
        list.add(nums[i]);
    }
    for(int j=0;j<n-k;j++){
        list.add(nums[j]);
    }
   for(int i=0;i<list.size();i++){
    nums[i]= list.get(i);
   }
  
       
    }
}