class Solution {
    public boolean isAnagram(String s, String t) {

        int[] freq = new int[26];

        if(s.length() != t.length()) {
            return false;
        }

        for(int i = 0; i < s.length(); i++) {
            int indx = s.charAt(i) - 'a';
            freq[indx]++;
        }


        for(int i = 0; i < t.length(); i++) {
            int indx = t.charAt(i) - 'a';

            if(freq[indx] == 0) {
                freq[indx]++;
            } else {
            freq[indx]--;
            }

        }

        for(int n : freq) {
            System.out.println("n: " + n);
            if(n > 0) {
                return false;
            }
        }

        return true;

    }
}
