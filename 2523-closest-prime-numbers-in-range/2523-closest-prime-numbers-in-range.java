class Solution {
    // making fucntion for check prime
    boolean isPrime(int n){
        if(n<2) return false;
        for(int i=2; i*i<=n; i++){
            if(n%i==0) return false;
        }
        return true;
    }
    public int[] closestPrimes(int left, int right) {
       int previous = -1;
       int minDifference = Integer.MAX_VALUE;
       int[] ans = {-1, -1};

       for(int i=left; i<=right; i++){
        // current num is prime
        if(isPrime(i)){

            // compare with previous prime 
            if(previous != -1 && i - previous < minDifference){
                minDifference = i - previous;
                ans[0] = previous;
                ans[1] = i;
            }
            previous = i;
        }
       }
       return ans;
    }
}