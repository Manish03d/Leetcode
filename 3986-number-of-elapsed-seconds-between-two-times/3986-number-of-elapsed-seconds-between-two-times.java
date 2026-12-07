class Solution {
    public int secondsBetweenTimes(String s, String t) {
        String t1[]=s.split(":");
        String t2[]=t.split(":");
        int h1=Integer.parseInt(t1[0])*3600+Integer.parseInt(t1[1])*60+Integer.parseInt(t1[2]);
        int h2=Integer.parseInt(t2[0])*3600+Integer.parseInt(t2[1])*60+Integer.parseInt(t2[2]);
        return h2-h1;
    }
}