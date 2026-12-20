class Solution {
    public int fib(int n) {
        int[] ans = new int[n+1];
        Arrays.fill(ans,-1);
        return fibo(n,ans);
    }
    public int fibo(int n,int[] ans){
        if(n<=1) return n;
        if(ans[n] != -1) return ans[n];
        return ans[n] = fibo(n-1,ans)+fibo(n-2,ans);
    }
}