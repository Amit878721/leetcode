class Solution {
public:
    int smallestAbsent(vector<int>& nums) {
        double s=0;
        for(int a : nums){
            s+=a;
        }
        double avg=(s)/nums.size();
        unordered_set<int> st (nums.begin(),nums.end());
        int k=(avg<0)?1:(int (avg)+1);
        while (st.count(k)){
            k++;
        }
        return k;
    }
};