class Solution {
    public int deleteAndEarn(int[] nums) {
        int max = 0;
        for (int num : nums) {
            if (num > max) {
                max = num;
            }
        }

        int[] sum = new int[max + 1];
        for (int num : nums) {
            sum[num] += num;
        }

        int[] dp = new int[max + 1];
        dp[0] = 0;
        dp[1] = sum[1];

        for (int i = 2; i <= max; i++) {
            int take = sum[i] + dp[i - 2];
            int skip = dp[i - 1];
            dp[i] = Math.max(take, skip);
        }

        return dp[max];
    }
}
