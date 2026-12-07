class Solution {
public:
    int titleToNumber(string columnTitle) {
        int ans = 0;
        for(int i=0; i<columnTitle.size(); i++){
            int temp = (columnTitle[i] - 64);
            ans = (ans * 26) + temp;
        }
        return ans;
    }
};