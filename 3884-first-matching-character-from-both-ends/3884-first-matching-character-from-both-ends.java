class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        // Check indices from left to right so the first match is guaranteed to be the smallest index
        for (int i = 0; i < n; i++) {
            // Compare the character at index i from the start with index (n - i - 1) from the end
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        // No matching symmetric characters found
        return -1;
    }
}