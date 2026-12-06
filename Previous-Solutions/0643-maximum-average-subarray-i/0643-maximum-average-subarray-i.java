class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int left =0;
        double sum=0,m=Integer.MIN_VALUE;
        for(int right = 0;right<nums.length;right++){
            sum += nums[right];
            if(right - left + 1 == k){
                m=Math.max(m,sum/k);
                sum -= nums[left++];
            }
        }
        return m;
    }
}