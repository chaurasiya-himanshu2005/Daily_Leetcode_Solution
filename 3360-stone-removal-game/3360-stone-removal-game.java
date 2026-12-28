class Solution {
    public boolean canAliceWin(int n) {
        int alice = 10;
        int count = 0;
        while(n>=alice){
            n -= alice;
            alice--;
            count++;
        }
        return count % 2 != 0;
    }
}