class Solution {
    public int countSpecialIntegers(int[] nums) {
        int max=100;
        int c[]=new int[max+1];
        int first[]=new int[max+1];
        int second[]=new int[max+1];
        int third[]=new int[max+1];
        for(int i=0;i<nums.length;i++){
            int x=nums[i];
            c[x]++;
            if(c[x]==1)
            first[x]=i;
            else if(c[x]==2)
            second[x]=i;
            else if(c[x]==3)
            third[x]=i;
        }
        int ans=0;
        for(int i=0;i<=max;i++){
            if(c[i]==3)
        if(first[i]+third[i]==2*second[i]) ans++;
        }
        
    return ans;
    }
}