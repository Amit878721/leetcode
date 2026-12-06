class Solution {
    public int majorityElement(int[] nums) {
        int e=0,c=0;
        for(int num:nums){
            if(c==0) e=num;
            c+=(num==e) ?1:-1;
        }
        return e;
    }
}