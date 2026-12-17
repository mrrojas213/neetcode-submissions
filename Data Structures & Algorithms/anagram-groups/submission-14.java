class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String n = new String(arr);
            if(!map.containsKey(n)){
                map.put(n, new ArrayList<>());
            }

            map.get(n).add(s);
        }

        return new ArrayList<>(map.values());
    }
}
