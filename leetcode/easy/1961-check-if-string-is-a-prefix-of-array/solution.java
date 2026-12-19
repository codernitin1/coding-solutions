class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String full = "";

        for (String word : words) {
            full = full + word;
            if (full.equals(s)) {
                return true;
            }
        }
        return false;
    }
}