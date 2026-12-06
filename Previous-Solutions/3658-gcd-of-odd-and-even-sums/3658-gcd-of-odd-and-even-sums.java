class Solution {
    public int gcdOfOddEvenSums(int n) {
        int a=0,b=0;
        for(int i=1;i<=n*2;i++){
            if(i%2==0) a+=i;
            else b+=i;
        }
        return A(a,b);
    }
    public static int A(int a,int b){
        if(b==0) return a;
        return A(b,a%b);
    }
}