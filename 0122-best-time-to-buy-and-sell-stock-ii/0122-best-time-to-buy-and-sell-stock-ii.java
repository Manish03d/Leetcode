class Solution {
    public int maxProfit(int[] arr) {
        int s=0;
        for(int i=0;i<arr.length-1;i++){
            int sum=arr[i+1]-arr[i];
            if(sum>0)
            s=s+sum;
        }
        return s;
    }
}