class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int count = 0, k = 0;
        long min = Long.MAX_VALUE;
        long sum = 0;

        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        for (int i = 0; i < n; i++) {
            sum += nums[i];
            count++;

            long sums = totalSum - sum;
            int c = n - count;

            long rightAvg = (c == 0) ? 0 : (sums / c);
            long ans = Math.abs((sum / count) - rightAvg);
            if (min > ans) {
                min = ans;
                k = i;
            }
        }
        return k;
    }
}
