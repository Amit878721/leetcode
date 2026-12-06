class Solution {
    public String reverseWords(String s) {
        StringBuilder str=new StringBuilder(s);
        int i=0,n=str.length();
        for(int k=0;k<n;k++){
            if(str.charAt(k)==' '||k==(n-1)){
                int e=(k==(n-1))? k+1:k;
                StringBuilder t=new StringBuilder(str.substring(i,e));
                t.reverse();
                str.replace(i,e,t.toString());
                i=k+1;
            }
        }
        s=str.toString();
        return s;
    }
}