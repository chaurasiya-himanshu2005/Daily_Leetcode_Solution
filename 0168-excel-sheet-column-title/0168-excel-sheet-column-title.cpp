class Solution {
public:
    string convertToTitle(int columnNumber) {
        string str = "";

        while (columnNumber > 0) {
            columnNumber--;
            char remainder = (char)(columnNumber % 26 + 'A');
            str += remainder;
            columnNumber /= 26;
        }
        reverse(str.begin(), str.end());
        return str;
    }
};