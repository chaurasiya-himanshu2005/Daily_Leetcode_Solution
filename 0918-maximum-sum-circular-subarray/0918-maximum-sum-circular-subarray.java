class Solution {
    public static int kadens(int[] nums){
        int currentSum = nums[0];
        int overallSum = nums[0];
        for(int i=1; i<nums.length; i++){
            if(currentSum + nums[i] > nums[i]){
                currentSum += nums[i];
            }else{
                currentSum = nums[i];
            }
                overallSum = (currentSum > overallSum) ? currentSum : overallSum;
        }
        return overallSum;
    }
    public int maxSubarraySumCircular(int[] nums) {
        if(nums.length == 0) return 0;
        int linearSum = kadens(nums);
        int totalSum = 0;
        for(int i=0; i<nums.length; i++){
            totalSum += nums[i];
            nums[i] *= -1;
        }
        int invertedSum = kadens(nums);

        int requiredSum = totalSum + invertedSum;
        if(requiredSum == 0){
            return linearSum;
        }
        int max =  (linearSum > requiredSum) ? linearSum : requiredSum;
        return max;
    }
}