class Solution {
    public int maxArea(int[] height) {
        int n=height.length,m=0;
        int s=0,e=n-1;
        while(s<e){
            if(height[s]<height[e]){
            m=Math.max(height[s]*(e-s),m);
            s++;
            }
            else{
            m=Math.max(height[e]*(e-s),m);
            e--;
           }  
        }
        return m;
    }
}