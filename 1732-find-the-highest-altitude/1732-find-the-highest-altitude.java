class Solution {
    public int largestAltitude(int[] gain) {
        int maxalt = 0;
        int curr = 0;
        int n = gain.length;
        for(int i=0;i<n;i++){
            curr += gain[i];
            maxalt = Math.max(curr, maxalt);
        }
        return maxalt;
    }
}