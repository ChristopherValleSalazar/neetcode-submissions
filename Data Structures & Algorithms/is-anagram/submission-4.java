class Solution {
    public boolean isAnagram(String s, String t) {

        Map<Character, Integer> seen = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            seen.put(s.charAt(i), seen.getOrDefault(s.charAt(i), 0) + 1);
        }

        for(int i = 0; i < t.length(); i++) {
            seen.put(t.charAt(i), seen.getOrDefault(t.charAt(i), 0) - 1);            
        }

        System.out.println(seen.values());

        for(int num : seen.values()) {
            if(num != 0) return false;
        }

        return true;
    }
}
