class Solution {
    static boolean isPrime(int n) {
        // code here
        
        
        if(n==1){
            return false;
        }
        int cnt=2;
        
        for(int i=2;i<n;i++){
            if(n%i==0){
                cnt++;
            }
        }
        
        return cnt==2?true:false;
    }
}