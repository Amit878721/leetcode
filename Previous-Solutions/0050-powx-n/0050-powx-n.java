class Solution {
    public double myPow(double x, int n) {
        Boolean f=true;
        if (n==0)return 1.0;
        else if(n<0){
            n=-n;
            f=false;
        }
        return (f)?A(x,n):(1/A(x,n));
    }
    public double A(double x,int n){
        if(n==0)return 1;
        double d=A(x,n/2);
        return (n%2==0)?d*d:d*d*x;
    }
}