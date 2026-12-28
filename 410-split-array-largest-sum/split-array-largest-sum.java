class Solution {
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int e=0;
        int s=0;
        for(int num : nums){
            s=Math.max(s,num);
            e+=num;
        }
        while(s<e){
            int mid=(s+e)/2;
            int sum=0;
            int p=1;
            for(int num : nums){
                sum+=num;
                if(sum>mid){
                    sum=num;
                    p++;
                }
            }
            if(p>k){
                s=mid+1;
            }else{
                e=mid;
            }
        }
        return s;
    }
}