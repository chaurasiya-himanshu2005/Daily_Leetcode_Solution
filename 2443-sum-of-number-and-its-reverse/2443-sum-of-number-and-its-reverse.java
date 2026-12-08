class Solution {
    int reverse(int i){
        int rev = 0;
        while(i>0){
            rev = rev * 10 + i % 10;
            i/= 10;
        }
        return rev;
    }
    public boolean sumOfNumberAndReverse(int num) {
        if(num == 0) return true;
        for(int i=1; i<num; i++){
            if(num == i + reverse(i)){
                return true;
            }
        }
        return false;
    }
}