class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int left=0, right=nums.length-1, operation=0;

        while(left<right){
            if(nums[left] + nums[right] == k){
                operation++;
                left++;
                right--;
            }else if(nums[left] + nums[right] < k) left++;
            else right--;
        }
        return operation;
    }
}