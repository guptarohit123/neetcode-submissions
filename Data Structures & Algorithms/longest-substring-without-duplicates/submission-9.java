class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0) {
            return 0;
        }
        
        int[] freq = new int[128];
        int max = 1;
        int L = 0;
        int R = 0;
        freq[s.charAt(L)]++;

        while(R < s.length() - 1) {
            R++;
            freq[s.charAt(R)]++;
            while(freq[s.charAt(R)] > 1) {
                freq[s.charAt(L)]--;
                L++;
            }
            max = Math.max(max , R - L + 1);
        }

        return max;
    }
}