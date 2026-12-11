class Solution {
    int factorial(int n) {
        // code here
               int pre = 1;
               for (int i = 1; i <= n; i++) {
                   pre *= i;
               }
               return pre;
    }
}
