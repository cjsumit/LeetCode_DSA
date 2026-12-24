class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        List<List<String>> ans = new ArrayList<>();
        for(int i = 0; i < strs.length; i++){
            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);
            String val = new String(ch);
            if(!map.containsKey(val)){
                map.put(val,new ArrayList<String>());
            }
            map.get(val).add(strs[i]);
        }
        for(String key : map.keySet()){
            ans.add(map.get(key));
        }
        return ans;
    }
}