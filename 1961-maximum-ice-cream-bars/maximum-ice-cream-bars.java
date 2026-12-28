class Solution {
    public int maxIceCream(int[] costs, int coins) {
        Arrays.sort(costs);
        int ans=0;
        int sum=0;
        for(int coin : costs){
            sum+=coin;
            if(sum>coins){
                break;
            }
            ans++;
        }
        return ans;
    }
}