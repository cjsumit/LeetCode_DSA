class Solution {
    public int lengthOfLongestSubstring(String s) {
            //ulangwar
            HashMap<Character,Integer> map = new HashMap<>();
            int i=0, j= 0,maxVal = 0;
            while(j<s.length()) {
                char ch = s.charAt(j);
                if (!map.containsKey(ch)) {
                    map.put(ch, j);
                    j++;
                }
                else{
                    int val = j-i;
                    maxVal = Math.max(maxVal,val);
                    i = Math.max(i,map.get(ch) + 1);
                    map.replace(ch,j);
                    j++;
                }
                int val = j-i;
                maxVal = Math.max(maxVal,val);
            }
            return maxVal;
        }
}