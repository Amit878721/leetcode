class Solution {
    public void reverseString(char[] s) {
        R(0,s);
    }
    public void R(int i,char[] s){
        int a=s.length-i-1;
        if( i>a) return;
        R(i+1 , s );
        char c=s[i];
        s[i]=s[a];
        s[a]=c;
    }
}