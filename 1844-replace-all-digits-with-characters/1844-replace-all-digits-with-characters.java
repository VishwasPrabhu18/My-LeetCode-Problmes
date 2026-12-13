class Solution {
    public String replaceDigits(String s) {
        char[] sChars = s.toCharArray();
        int len = s.length();

        for(int i=0; i<len; i++) {
            if(sChars[i] < 'a') {
                sChars[i] = (char) (sChars[i-1] + (sChars[i] - '0'));
            }
        }

        return new String(sChars);
    }
}