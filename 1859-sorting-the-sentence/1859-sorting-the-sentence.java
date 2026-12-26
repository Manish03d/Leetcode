class Solution {
    public String sortSentence(String s) {
        String[]arr=s.split(" ");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                int k = arr[j].charAt(arr[j].length() - 1) - '0';
                int l = arr[j + 1].charAt(arr[j + 1].length() - 1) - '0';
                if(k>l){
                    String temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i].substring(0, arr[i].length() - 1);
        }
        
        return String.join(" ", arr);
    }
}