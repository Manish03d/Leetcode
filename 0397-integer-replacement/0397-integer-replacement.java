class Solution {
    public int integerReplacement(int n) {
        if(n==1)return 0;
        long temp=n;
        int c=0;
        
        while(temp!=1){
            if(temp%2==0){
                temp/=2;
            }
            else if(temp==3 || temp%4==1){
                temp=temp-1;
            }
            else{
                temp=temp+1;
            }
            c++;
        }
        return c;
    }
}
