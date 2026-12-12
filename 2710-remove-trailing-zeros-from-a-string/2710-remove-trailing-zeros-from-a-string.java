class Solution {
    public String removeTrailingZeros(String num) {
        int i=num.length()-1;
        for(;i>=0 && num.charAt(i)=='0';){
        i--;}
        return num.substring(0,i+1);
    }
}