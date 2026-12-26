class Solution {
    public boolean armstrongNumber(int n) {
        // code here
        
        int original_n=n;
        
        
        int ans=0;
        int cnt=cnt_digits(n);
        while(n>0){
            int rem=n%10;
            ans+=Math.pow(rem,cnt);
            n=n/10;
        }
        return ans==original_n;
    }
    
    public int cnt_digits(int n){
        
        int cnt=0;
        
        while(n>0){
            cnt++;
            n=n/10;
        }
        return cnt;
    }
}