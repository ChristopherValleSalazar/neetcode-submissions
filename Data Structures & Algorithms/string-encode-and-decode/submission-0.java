class Solution {

    public String encode(List<String> strs) {

        StringBuilder sb = new StringBuilder();

        for(String word : strs) {
            int wordLen = word.length();
            sb.append(wordLen + "#" + word);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> decodedList = new ArrayList<>();
        int i = 0;

        while(i < str.length()) {
            int j = i;
            while(str.charAt(j) != '#') {
                j++;
            }

            int wordLen = Integer.parseInt(str.substring(i, j));
            int lenToSkip = j + 1 + wordLen;

            String word = str.substring(j+ 1, lenToSkip);
            decodedList.add(word);

            i = lenToSkip;
        }

        return decodedList;
    }
}
