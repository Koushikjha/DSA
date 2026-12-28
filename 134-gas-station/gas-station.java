class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totgas=0;
        int totcost=0;
        int n=gas.length;
        for(int i=0;i<n;i++){
            totgas+=gas[i];
            totcost+=cost[i];
        }
        if(totcost>totgas){
            return -1;
        }
        int idx=0;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=gas[i]-cost[i];
            if(sum<0){
                idx=i+1;
                sum=0;
            }
        }
        return idx;
    }
}