class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int s=0,e=0,k=1;
        while(e<n){
            int t=nums[e];
            if(t!=nums[s]){
               s++;
               k++;
               nums[s]=nums[e];
            }
                e++;
        }
        return k;
    }
}