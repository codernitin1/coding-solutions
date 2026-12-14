class Solution {
    int getCount(String s, int k) {
        int[] groupCount = new int[26];
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char current = s.charAt(i);
           if (i == 0 || s.charAt(i - 1) != current) {
                groupCount[current - 'a']++;
            }
        }

        int result = 0;
        for (int count : groupCount) {
            if (count == k) {
                result++;
            }
        }

        return result;
    }
}