class Solution {
    public int findGCD(int[] nums) {
        int min =Integer.MAX_VALUE,max=Integer.MIN_VALUE;
        for(int i =0; i<nums.length; i++){
            min = Math.min(nums[i],min);
            max = Math.max(nums[i],max);
        }
        // System.out.print(min+" "+max);
        // return -1;
        return gcd(min,max);
    }
    public int gcd(int a, int b){
        while(b != 0){
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }
}