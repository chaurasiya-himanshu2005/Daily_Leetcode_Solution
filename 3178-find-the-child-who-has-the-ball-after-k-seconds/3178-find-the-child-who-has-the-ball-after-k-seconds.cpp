class Solution {
public:
    int numberOfChild(int n, int k) {
        int cycle = 2 * (n-1);
        k = k % cycle;
        if(k < n) return k;
        else return cycle - k;
    }
};