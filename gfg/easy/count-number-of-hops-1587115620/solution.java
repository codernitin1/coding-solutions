class Solution {
    static int countWays(int n) {
        if (n == 1) return 1;
        if (n == 2) return 2;
        if (n == 3) return 4;

        int pre3 = 1; 
        int pre2 = 2;
        int pre1 = 4; 

        for (int i = 4; i <= n; i++) {
            int curr = pre1 + pre2 + pre3;
            pre3 = pre2;
            pre2 = pre1;
            pre1 = curr;
        }

        return pre1;
    }
}