
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequency of each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Count distinct characters
        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        // Sort frequencies
        java.util.Arrays.sort(freq);

        // Remove characters with smallest frequencies
        int deletions = 0;
        int remove = distinct - k;

        for (int i = 0; i < 26 && remove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                remove--;
            }
        }

        return deletions;
    }
}