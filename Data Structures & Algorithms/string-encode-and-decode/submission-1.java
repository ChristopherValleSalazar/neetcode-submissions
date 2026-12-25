class Solution {

    public String encode(List<String> strs) {

        StringBuffer sb = new StringBuffer();

        for(String s : strs) {

            int len = s.length();
            sb.append(len + "#" + s);
        }

        return sb.toString();


    }

    public List<String> decode(String str) {

        List<String> decode = new ArrayList<>();
        int i = 0;

        while(i < str.length()) {
            int j = i;
            
            while(str.charAt(j) != '#') {
                j++;
            }

            int len = Integer.parseInt(str.substring(i, j));
            String s = str.substring(j + 1, j + len + 1);
            decode.add(s);

            i = j + len + 1;
        }




        return decode;
    }
}
