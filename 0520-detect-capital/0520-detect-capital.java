class Solution {
    public boolean detectCapitalUse(String str) {
        if(str.equals(str.toUpperCase()))return true;
        if(str.equals(str.toLowerCase()))return true;
        String rest = str.substring(1);
        if (rest.equals(rest.toLowerCase())) return true;
        return false;
    }
}