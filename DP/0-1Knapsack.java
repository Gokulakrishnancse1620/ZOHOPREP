class Solution {
    public int knapsack(int W, int val[], int wt[]) {
        // code here
        int[] dp=new int[W+1];
        for(int i=0;i<val.length;i++){
            for(int j=W;j>=wt[i];j--){
                dp[j]=Math.max(dp[j],val[i]+dp[j-wt[i]]);
            }
        }
        return dp[W];
    }
}

[0, 0, 0, 0, 3]
[0, 0, 0, 3, 3]
[0, 0, 3, 3, 3]
[0, 0, 3, 3, 3]

