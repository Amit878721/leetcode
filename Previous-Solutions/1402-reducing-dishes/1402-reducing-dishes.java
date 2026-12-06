class Solution {
    public int maxSatisfaction(int[] satisfaction) {
        Arrays.sort(satisfaction);
        int s=0,a=0;
        for(int i=satisfaction.length-1;i>=0;i--){
            s += satisfaction[i];
            if(s<0) 
            break;
            a+=s;
        }
        return a;
    }
}