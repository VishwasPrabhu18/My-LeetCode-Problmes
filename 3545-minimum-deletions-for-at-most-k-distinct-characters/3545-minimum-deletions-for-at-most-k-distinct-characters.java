class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Sort frequencies in ascending order
        Arrays.sort(freq);

        int ans = 0;

        // Delete all occurrences of characters
        // having the smallest frequencies
        for (int i = 0; i < 26 - k; i++) {
            ans += freq[i];
        }

        return ans;
    }
}