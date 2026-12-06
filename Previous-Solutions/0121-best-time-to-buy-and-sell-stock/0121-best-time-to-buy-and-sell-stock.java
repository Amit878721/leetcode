class Solution {
    public int maxProfit(int[] prices) {
        ArrayList<Integer> p=new ArrayList<>();
        for(int x:prices)
        p.add(x);
        int n=p.size(),min=p.get(0),maxprofit=0;
        for(int i:p){
            if(i<min)
            min=i;
            if(i-min>maxprofit){
            maxprofit=i-min;
            }
        }
        return maxprofit;
    }
}