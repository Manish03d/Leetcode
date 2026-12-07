class Solution {
    public int minMoves(int[] nums) {
        int n=nums.length;
        int ans=0;
        int max = Arrays.stream(nums).max().orElseThrow(); 
        for(int j=0;j<n;j++){
            ans+=max-nums[j];
        }
        return ans;
    }
}