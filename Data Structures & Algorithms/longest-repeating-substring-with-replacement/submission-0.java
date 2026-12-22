class Solution {
    public int characterReplacement(String s, int k) {
        
        int left = 0;
        Map<Character, Integer> map = new HashMap<>();
        int maxRepeat = 0;
        int maxFreq = 0;

        for(int i = 0; i < s.length(); i++) {

            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
            maxFreq = Math.max(maxFreq, map.get(s.charAt(i)));

            while(maxFreq + k < (i - left + 1)) {
                map.put(s.charAt(left), map.getOrDefault(s.charAt(left), 0) - 1);
                left++;
            }

            maxRepeat = Math.max(maxRepeat, (i - left + 1));
        }
        return maxRepeat;
    }
}
