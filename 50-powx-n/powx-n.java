class Solution {
    public double myPow(double x, int n) {
        long m = Math.abs((long)n) ;
       double ans = 1.0;
       if(m < 0){
        x = 1.0/x;
        m = -m;
       }
       while(m > 0){
        if(m % 2 == 1){
            ans *= x;
        }
        x = x*x;
        m = m/2;
       }
       if(n < 0){
        ans = 1.0/ans;
       }
       return ans;
    }
}