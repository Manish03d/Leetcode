class Solution {
    public int countSegments(String s) {
        String []sb=s.split(" ");
        int count =0;
        for(int i=0;i<sb.length;i++){
            if(!sb[i].isEmpty())count++;
        }
        return count;
    }
}