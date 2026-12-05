class Solution {
    //Brute Fore using HashMap, T.C = O(n), A.S = O(n)
    public int singleNumber(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int ele : nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        for(int key : map.keySet()){
            if(map.get(key) == 1) return key;
        }
        return -1;
    }
    //Brute Fore using for loop , T.C = O(n^2)
    // public int singleNumber(int[] nums) {
    //     int  n = nums.length;
    //     for(int i =0; i<n; i++){
    //         int count =0;
    //         for(int j = 0; j<n; j++){
    //             if(i !=j && nums[i]==nums[j]) count++;
    //         }
    //         if(count == 0) return nums[i];
    //     }
    //     return -1;
    // }
}