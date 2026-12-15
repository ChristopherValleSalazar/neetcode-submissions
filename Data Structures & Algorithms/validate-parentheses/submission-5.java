class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> map = new HashMap<>(
            Map.of(']', '[', '}', '{', ')', '('));

        for(int i = 0; i < s.length(); i++) {
            char currLetter = s.charAt(i);

            if(!stack.isEmpty() && (currLetter == ']' || currLetter == ')' || currLetter == '}')) {
                if(stack.pop() != map.get(currLetter)) {
                    return false;
                }

            } else {               
                stack.push(currLetter);
            }
        } 

        return stack.isEmpty();

    }
}
