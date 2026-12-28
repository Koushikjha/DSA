class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int sum=0;
        for(int pile : piles){
            sum=Math.max(sum,pile);
        }
        int s=1;
        int e=sum;
        while(s<e){
            int mid=(s+e)/2;
            int tot=0;
            for(int pile : piles){
                tot+=pile/mid;
                if(pile%mid!=0){
                    tot++;
                }
            }
            if(tot>h){
                s=mid+1;
            }else{
                e=mid;
            }
        }
        return s;
    }
}