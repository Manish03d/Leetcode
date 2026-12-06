class Solution {
    public int countPoints(String rings) {
        int[] ar = new int[10];
        int[] br = new int[10];
        int[] cr = new int[10];
        for (int i = 0; i < rings.length(); i += 2) {
            if (rings.charAt(i) == 'R') {
                ar[rings.charAt(i + 1) - 48] = 1;
            } else if (rings.charAt(i) == 'G') {
                br[rings.charAt(i + 1) - 48] = 1;
            } else if (rings.charAt(i) == 'B') {
                cr[rings.charAt(i + 1) - 48] = 1;
            }
        }
        int cnt = 0;
        for (int i = 0; i < 10; i++) {
            if (ar[i] == 1 && br[i] == 1 && cr[i] == 1) {
                cnt++;
            }
        }
        return cnt;
    }
}