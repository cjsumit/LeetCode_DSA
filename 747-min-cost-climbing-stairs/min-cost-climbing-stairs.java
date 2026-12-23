class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] ans = new int[cost.length+1];
        Arrays.fill(ans,-1);
        return Math.min(cost(0, cost,ans), cost(1, cost,ans));
    }

    public int cost(int i, int[] arr,int[] ans) {
        if (i >= arr.length) return 0;
        if(ans[i] != -1) return ans[i];
        int pick = arr[i] + cost(i + 1, arr,ans);
        int skip = arr[i] + cost(i + 2, arr,ans);
        return ans[i] = Math.min(pick, skip);
    }
}