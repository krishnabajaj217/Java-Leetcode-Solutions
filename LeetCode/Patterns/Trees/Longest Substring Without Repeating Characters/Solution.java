
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int ml = 0;

        for(int i = 0; i < s.length(); i++) {
            HashSet<Character> set = new HashSet<>();

            for(int j = i; j < s.length(); j++) {
                char c = s.charAt(j);

                if(set.contains(c)) {
                    break;
                }
                set.add(c);
                ml = Math.max(ml, j - i + 1);
            }
        }

        return ml;
    }
}
