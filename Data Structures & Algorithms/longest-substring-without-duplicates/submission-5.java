class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int l = 0;
        int r = 0;
        int res = 0;
        while (r < s.length()) {
            char c = s.charAt(r);
            if (set.contains(c)) {
                while (l < r && set.contains(c)) {
                    set.remove(s.charAt(l));
                    l++;
                }
            } 
            set.add(c);
            res = Math.max(res, set.size());
            r++;
        }
        return res;
    }
}
