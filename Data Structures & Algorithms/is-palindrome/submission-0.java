class Solution {
    public boolean isPalindrome(String s) {
        
        char[] characters = s.toCharArray();
        int right = characters.length - 1;
        int left = 0;

        while(left < right) {
            if(!Character.isLetterOrDigit(characters[left])) {
                left++;
            }
            else if(!Character.isLetterOrDigit(characters[right])) {
                right--;
            } else {
                if(Character.toLowerCase(characters[left]) != Character.toLowerCase(characters[right])) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;

    }
}
