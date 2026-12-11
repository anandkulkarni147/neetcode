class Solution {
    public int characterReplacement(String s, int k) {
        int [] freq = new int[26];
        int l = 0;
        int r = 0;
        int max = 0;
        int res = 0;
        while (r < s.length()) {
            char c = s.charAt(r);
            freq[c-'A']++;
            max = Math.max(max, freq[c-'A']);
            if (r-l+1 - max > k) {
                freq[s.charAt(l)-'A']--;
                l++;
            }
            res = Math.max(res, r-l+1);
            r++;
        }
        return res;
    }
}