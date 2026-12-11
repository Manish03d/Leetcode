class Solution {
    public String finalString(String ss) {
        char[]ch=ss.toCharArray();
        StringBuffer sb=new StringBuffer();
        for(char s:ch)
        {
            if(s=='i')
            sb.reverse();
            else
            sb.append(s);
        }
        return sb.toString();
    }
}