class Solution {
    public int numSub(String s) {
     int n=s.length(),mod=(int)(1e9 + 7);
     long count=0,t=0;
     for(int i=0;i<n;i++){
        if(s.charAt(i)=='1'){
        t++;
        count=(count+t)%mod;
        }
        else
        t=0;
     }   
     return (int)count;
    }
}