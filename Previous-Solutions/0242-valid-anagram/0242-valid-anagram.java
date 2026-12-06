class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
        return false;
         int f[] =new int[256];
        for(int i=0;i<s.length()&&i<t.length();i++){
            f[s.charAt(i)]++;
            f[t.charAt(i)]--;
        }
        for(int i=0;i<256;i++){
            if(f[i]!=0) return false;
        }
        return true;
    }
}