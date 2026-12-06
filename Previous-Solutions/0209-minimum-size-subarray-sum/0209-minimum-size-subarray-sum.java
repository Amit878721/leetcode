class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0,s=0,L=Integer.MAX_VALUE,r=0,n=nums.length;
        while(r<n || s>=target){
            if(L==1) return 1;
            if(s>=target){
                L=Math.min(L,r - l);
                s-=nums[l++];
                }
            else{
                s+=nums[r++];
            }
        }
        return (L==Integer.MAX_VALUE)? 0:L;
    }
}