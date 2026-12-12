class Solution {
    public boolean checkIfPangram(String s) {
        char[] arr=s.toCharArray();
        int[] ch=new int [256];
        if(s.length()<26)return false;
        Arrays.sort(arr);

        for(int i=0;i<arr.length;i++){
            ch[arr[i]]++;
        }
        for(int i=97;i<=122;i++){
            if(ch[i]==0)return false;
        }
        return true;
    }
}