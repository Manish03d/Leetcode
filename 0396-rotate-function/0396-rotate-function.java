class Solution {
    public int maxRotateFunction(int[] nums) {
        long sum = 0;
        long n = nums.length;
        long curr = 0;
        
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            curr += (long) i * nums[i];
        }
        
        long ans = curr;
        for (int i = 1; i < n; i++) {
            curr = curr - sum + n * nums[i - 1];
            ans = Math.max(ans, curr);
        }
        
        return (int) ans;
    }
}
