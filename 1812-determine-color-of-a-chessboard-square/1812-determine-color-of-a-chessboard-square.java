class Solution {
    public boolean squareIsWhite(String coordinates) {
        char s=coordinates.charAt(0);
        int n=coordinates.charAt(1) -'0';
        if(s=='a' || s=='c' || s=='e' || s=='g')
        return n%2==0;
        else
        return n%2!=0;
    }
}