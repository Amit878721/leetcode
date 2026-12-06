class Solution {
    public int removeElement(int[] nums, int val) {
        int t=0,c=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[t++]=nums[i];
                c++;
            }
        }
        return c;
    }
}