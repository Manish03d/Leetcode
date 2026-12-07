class Solution {
    public boolean checkGoodInteger(int n) {
        int s=0,ss=0,temp=n,digit=0;
        while(temp>0){
            digit=temp%10;
            s+=digit;
            ss+=digit*digit;
            temp/=10;
        }
        if(ss-s>=50)return true;
        return false;
    }
}