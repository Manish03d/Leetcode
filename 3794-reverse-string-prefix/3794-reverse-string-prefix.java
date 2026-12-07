class Solution {
    public String reversePrefix(String s, int k) {
        if(k==1)return s;
        char[]arr=new char[s.length()];
        char[]arr1=new char[s.length()];
        int c=0;
        for(char ch:s.toCharArray()){
            arr[c++]=ch;
        }
        for(int i=0;i<s.length();i++){
            arr1[i]=arr[i];
        }
        int j=0;
        for(int i=k-1;i>=0;i--){
            arr1[j++]=arr[i];
        }
        String str=new String(arr1);
        return str;
    }
}