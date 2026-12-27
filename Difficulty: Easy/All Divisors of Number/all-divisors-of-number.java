class Solution {
    public ArrayList<Integer> getDivisors(int n) {
        // code here
        
        ArrayList<Integer> ans=new ArrayList<>();
        
        
        if(n==1){
            ans.add(1);
            return ans;
        }
        //odd numbers
        if(n%2!=0 && isPrime(n)){
               ans.add(1);
               ans.add(n);
               return ans; 
        }
           else{
               for(int i=1;i*i<=n;i++){
                   if(n%i==0){
                       if(i*i==n){
                       ans.add(i);
                   }
                   else{
                       ans.add(i);
                       ans.add(n/i);
                   }
                   }
               }
           }
        
        Collections.sort(ans);
        return ans;
    }
    
    public boolean isPrime(int n){
        
        // The number 0 is not prime    
        if(n==0){
            return false;
        }
        
        // The number 2 is prime
        if(n==2){
            return true;
        }
        
        
        //The number which is divisible by 2 is not prime
        if(n%2==0){
            return false;
        }
        
        for(int i=3;i*i<=n;i++){
            //Any number divisble by i is not prime
            if(n%i==0){
                return false;
            }
        }
        
        return true;
    }
}