class Solution {
    public int absDifference(int[] nums, int k) {
        int n=nums.length;
         int s=0,l=0;
        Arrays.sort(nums);
        for(int i=0;i<k;i++)
            s+=nums[i];
        for(int i=n-1;i>=n-k;i--)
            l+=nums[i];
        return Math.abs(l-s);
    }
}