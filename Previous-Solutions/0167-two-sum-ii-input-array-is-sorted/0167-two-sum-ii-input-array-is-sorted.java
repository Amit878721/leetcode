class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length;
        int []arr=new int [2];
        int s=0,e=n-1;
        while (s<e){
            int t=(numbers[s]+numbers[e]);
            if(t==target){
                arr[0]=s+1;
                arr[1]=e+1;
                return arr;
            }
            else if(t<target)
            s++;
            else
            e--;
        }
        return arr;
    }
}