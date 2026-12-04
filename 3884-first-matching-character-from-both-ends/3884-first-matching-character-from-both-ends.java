class Solution {
    public int firstMatchingIndex(String s) {
        int idx = 0;
        int len = s.length();
        
        while(idx < len) {
            if(s.charAt(idx) == s.charAt(len - idx - 1)) {
                return idx;
            }
            idx++;
        }
        
        return -1;
    }
}