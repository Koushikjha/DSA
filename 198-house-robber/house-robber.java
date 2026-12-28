class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n<2){
            return nums[0];
        }
        int curr=nums[0];
        int prev=Math.max(nums[0],nums[1]);
        for(int i=2;i<n;i++){
            int sum=Math.max(nums[i]+curr,prev);
            curr=prev;
            prev=sum;
        }
        return prev;
    }
}