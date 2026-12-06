class Solution {
    public boolean isPalindrome(String s) {
        if(A(s,0,s.length()-1))  return true;
        else return false;
    }
    static boolean A(String s,int i, int j){
        if(i>=j) return true;
        char t=s.charAt(i),l=s.charAt(j);
        if(Character.isLetterOrDigit(t))
        {if(t>='A'&&t<='Z') t= (char)(32+t);}
        else return A(s,i+1,j);
        if(Character.isLetterOrDigit(l))
        {if(l>='A'&&l<='Z') l= (char)(32+l);}
        else return A(s,i,j-1);
        if(l==t) return A(s,i+1,j-1);
        return false;
}}