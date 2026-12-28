class Solution {
    public boolean isValid(String s) {

        if(s.length() % 2 != 0) {
            return false;
        }


        Map<Character, Character> map = new HashMap<>();
            map.put(')', '(');
            map.put(']', '[');
            map.put('}', '{');

        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++){ 
            char c = s.charAt(i);

            if(!stack.isEmpty() && map.containsKey(c)) {
                if(stack.pop() != map.get(c)) {
                    return false;
                }
            } else {
                stack.push(c);
            }
        }

        return stack.isEmpty();
    }
}
