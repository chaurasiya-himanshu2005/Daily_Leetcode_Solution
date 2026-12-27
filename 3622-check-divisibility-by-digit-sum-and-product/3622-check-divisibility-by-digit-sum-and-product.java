class Solution {
    public boolean checkDivisibility(int n) {
        if(n<10) return false;
        int sum=0, pt=1;
        int temp = n;
        while(n>0){
            sum += n%10;
            pt *= n%10;
            n/=10;
        }
        if(temp%(pt+sum)==0) return true;
        else return false;
    }
}