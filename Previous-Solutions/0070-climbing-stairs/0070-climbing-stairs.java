class Solution {
    private int[] m;
    public int climbStairs(int n) {
        m=new int [n+1];
       return A(n);
    }
    public int A(int n){
         if(n==0||n==1) return 1;
        if(m[n]!=0) return m[n];
        m[n]= A(n-1)+A(n-2);
        return m[n];
    }
}