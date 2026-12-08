class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long total=0;
        for(int num : nums){
            total+=num;
        }
        long sum=0;
        long min=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            long l=(i+1)==0?0:sum/(i+1);
            long r=(n-i-1)==0?0:(total-sum)/(n-i-1);
            long s=Math.abs(l-r);
            if(s<min){
                min=s;
                ans=i;
            }
        }
        return ans;
    }
}