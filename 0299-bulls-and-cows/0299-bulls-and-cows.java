class Solution {
    public String getHint(String secret, String guess) {
        int c = 0;
        int k = 0;
        int n = secret.length();
        
        boolean[] secretUsed = new boolean[n];
        boolean[] guessUsed = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (secret.charAt(i) == guess.charAt(i)) {
                c++;
                secretUsed[i] = true;
                guessUsed[i] = true;
            }
        }

        for (int i = 0; i < n; i++) {
            if (secretUsed[i]) continue;

            if (guess.indexOf(secret.charAt(i)) != -1) {
                for (int j = 0; j < n; j++) {
                    if (!guessUsed[j] && secret.charAt(i) == guess.charAt(j)) {
                        k++;
                        guessUsed[j] = true;
                        break;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder(c + "A" + k + "B");
        return sb.toString();
    }
}
