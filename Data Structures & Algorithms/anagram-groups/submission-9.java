class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> list = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
      

        for(int i = 0; i < strs.length; i++) {
            int[] freq = new int[26];
            for(int j = 0; j < strs[i].length(); j++) {
                freq[strs[i].charAt(j) - 'a']++;
            }

            String s = Arrays.toString(freq);

            if(map.containsKey(s)) {
                map.get(s).add(strs[i]);
            } else {
                map.put(s, new ArrayList<>());
                map.get(s).add(strs[i]);
            }

            
        }

        for(List<String> s : map.values()) {
            list.add(s);
        }

        return list;

    }
}
