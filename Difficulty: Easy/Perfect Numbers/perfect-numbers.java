class Solution {
    static boolean isPerfect(int n) {
        // code here
       
    //  tc=O(N) and sc=O(1)
    //  int factors_sum=0; 
    //  for(int i=;i<n;i++){
    //      if(n%i==0){
    //       factors_sum+=i;  
    //   }
    //  }
    //   return factors_sum==n;
    
    
    //tc->O(squart(n)) and sc=O(1)
    if(n==1)return false;
    int sum=1;
    for(int i=2;i*i<=n;i++){
        
        if(n%i==0){
            
            if(i*i==n){
                sum+=i;//to avoid duplicates pairs
            }
            else{
                sum+=i+n/i;
            }
        }
    }
    
    return sum==n;
    
    
    }
    
    
};