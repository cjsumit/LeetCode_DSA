// class Solution {
//     public int bulbSwitch(int n) {
//         int[] ans = new int[n];
//         Arrays.fill(ans,-1);
//         // int round = 1;
//         for(int i =1; i<n; i++){
//             if(ans[i] % i == 0) ans[i] = 0;
//             else ans[i] = -1;
//         }
//         int count =0;
//         for(int i =0; i<n; i++){
//             if(ans[i] != 0) count++;
//         }
//         return count;
//     }
// }


class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}