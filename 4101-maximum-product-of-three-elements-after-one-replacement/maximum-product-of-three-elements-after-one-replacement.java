class Solution {
    public long maxProduct(int[] nums) {
        long ans=0;
        int n=nums.length;
        for(int i=0;i<n;i++ ){
            nums[i]=Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        long a=nums[n-1];
        long b=nums[n-2];
        long c=100000;
        return (long)(a*b*c);
    }
}