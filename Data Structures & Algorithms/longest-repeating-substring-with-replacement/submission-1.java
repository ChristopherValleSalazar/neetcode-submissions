class Solution {
    public int characterReplacement(String s, int k) {
        
        int left = 0;
        Map<Character, Integer> map = new HashMap<>();

        int[] freq = new int[26];
        int maxRepeat = 0;
        int maxFreq = 0;

        for(int i = 0; i < s.length(); i++) {
            int indx = s.charAt(i) - 'A';
            freq[indx]++;

            // map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
            maxFreq = Math.max(maxFreq, freq[indx]);

            while(maxFreq + k < (i - left + 1)) {
                int indx1 = s.charAt(left) - 'A';
                freq[indx1]--;
                left++;
            }

            maxRepeat = Math.max(maxRepeat, (i - left + 1));
        }
        return maxRepeat;
    }
}
