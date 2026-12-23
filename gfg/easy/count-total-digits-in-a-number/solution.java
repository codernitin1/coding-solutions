class Solution {
    public int countDigits(int n) {
        // Code here
        if(n==0) return 1;
        int count=0;
        while(n>0){
            int lastdigit = n%10;
            n = n/10;
            count++;
        }
        return count;
    }
}