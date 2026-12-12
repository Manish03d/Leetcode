class Solution {
    public boolean rotateString(String s, String goal) {
        StringBuilder str=new StringBuilder(goal);
        for(int i=0;i<goal.length();i++){
            String sb=str.substring(i) + str.substring(0,i);
            if(sb.equals(s))return true;
        }
        return false;
    }
}