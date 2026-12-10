class Solution {
    public int absDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int min=0;
        int max=0;
        for(int i=0;i<k;i++){
            max+=nums[i];
            min+=nums[nums.length-i-1];
        }
        return Math.abs(max-min);
    }
}