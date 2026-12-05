class Solution {
    static int[] ans;
    public int rob(int[] nums) {
        ans = new int[nums.length];
        Arrays.fill(ans,-1);
        return loot(0, nums);
    }
    int loot(int i, int[] nums){
        if(i>= nums.length) return 0;
        if(ans[i] != -1) return ans[i];
        int pick = nums[i] + loot(i+2, nums);
        int skip = loot(i+1,nums);
        return ans[i] = Math.max(pick,skip);
    }
}