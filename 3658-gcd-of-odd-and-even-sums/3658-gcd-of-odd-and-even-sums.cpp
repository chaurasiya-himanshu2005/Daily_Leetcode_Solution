class Solution {
public:
    int gcdOfOddEvenSums(int n) {
    int sum = 0;
    int sum2 = 0;

    for (int i = 0; i < n; i++) {
        sum += (2 * i + 1);
    }

    // first n even numbers
    for (int i = 1; i <= n; i++) {
        sum2 += (2 * i);
    }

    while (sum2 != 0) {
        int temp = sum2;
        sum2 = sum % sum2;
        sum = temp;
    }

    return sum;
}
};