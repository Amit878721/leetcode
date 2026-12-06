class Solution {
    public int subarraySum(int[] nums, int k) {
        int c=0,n=nums.length;
        int [] p=new int[n];
        p[0]=nums[0];
        for(int i=1;i<n;i++){
            p[i]=p[i-1]+nums[i];
        }
        for(int s=0;s<n;s++){
            for(int e=s;e<n;e++){
                int sum=p[e] - ((s>0)?p[s-1]:0);
                if(sum==k) c++;
            }
        }
        return c;
    }
}