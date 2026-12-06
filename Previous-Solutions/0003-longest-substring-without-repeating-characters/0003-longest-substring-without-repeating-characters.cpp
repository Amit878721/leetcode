class Solution {
public:
    int lengthOfLongestSubstring(string s) {
        int l=0,Length=0,maxLength=0;
        bool a[128]={}; // default 0-> false
        for(int r=0;r<s.size();r++){
            if(a[s[r]]){
                while(a[s[r]]){
                    Length--;
                    a[s[l++]] = false;
                }
            }
            a[s[r]]=true;
            Length++;
            maxLength=max(Length,maxLength);
        }
        return maxLength;
    }
};