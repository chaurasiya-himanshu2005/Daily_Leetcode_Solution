class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        for(int ele : nums1){
            set.add(ele);
        }
        TreeSet<Integer> set2 = new TreeSet<>();
        for(int i=0; i<nums2.length; i++){
            if(set.contains(nums2[i])){
                set2.add(nums2[i]);
            }
        }
        if(set2.isEmpty()) return -1;
        return set2.first();
    }
}