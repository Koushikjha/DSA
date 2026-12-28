class Solution {
    public int trap(int[] height) {
        int s=0;
        int e=height.length-1;
        int ltop=0;
        int rtop=0;
        int ans=0;
        while(s<e){
            if(height[s]<height[e]){
                if(height[s]>ltop){
                    ltop=height[s];
                }else{
                    ans+=ltop-height[s];
                }
                s++;
            }else{
                if(height[e]>rtop){
                    rtop=height[e];
                }else{
                    ans+=rtop-height[e];
                }
                e--;
            }
            
        }
        return ans;
    }
}