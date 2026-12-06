class Solution {
public:
    vector<string> readBinaryWatch(int turnedOn) {
        vector<string> result;
        for(int a=0;a<12;a++){
            for(int b=0;b<60;b++){
                if(__builtin_popcount(a)+__builtin_popcount(b)==turnedOn){
                    result.push_back(to_string(a)+":"+(b<10?"0":"")+to_string(b));
                }
            }
        }
        return result;
    }
};