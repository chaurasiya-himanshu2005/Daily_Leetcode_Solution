class Solution {
public:
    int addDigits(int num) {
         int sum = 0, temp;
    while(num>0){
        int digit = num%10;
        sum += digit;
        num /= 10;
        if(sum<10 && num==0) return sum;
        else if(sum>=10 && num==0){
            num = sum;
            sum=0;
        }
    }
    return sum;
    }
};