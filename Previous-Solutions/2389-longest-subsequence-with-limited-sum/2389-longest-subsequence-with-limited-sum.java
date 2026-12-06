class Solution {
    public int S(int s, int [] a, int n){
        int l=0,r=n-1,ans=0;
        while(l<=r){
            int m=l+(r-l)/2;
            if(a[m]>s){
                r=m-1;
            }
            else{
                ans=m+1;
                l=m+1;
            }
        }
        return ans;
    }
    public int[] answerQueries(int[] nums, int[] queries) {
        int n=nums.length , m=queries.length;
        Arrays.sort(nums);
        int [] ans = new int[m];
        int [] a = new int [n];
        a[0]=nums[0];
        for(int i=1;i<n;i++){
            a[i]=a[i-1]+nums[i];
        }
        for(int i=0;i<m;i++){
            ans[i]= S(queries[i],a,n);
        }
        return ans;
    }
}