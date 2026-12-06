class Solution {
    public int minAbsoluteDifference(int[] nums) {
        int i=-1,j=-1,x;
        int mindif=Integer.MAX_VALUE;
        for(x=0;x<nums.length;x++){
            if(nums[x]==1){ i=x;
            if(j!=-1) mindif=Math.min(mindif,Math.abs(i-j));}
            else if(nums[x]==2){
                j=x;
                if(i!=-1)
                mindif=Math.min(mindif,Math.abs(i-j));}
        }
        if(mindif==Integer.MAX_VALUE) return -1;
        return mindif;
    }
}