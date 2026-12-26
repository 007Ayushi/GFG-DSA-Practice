class Solution {
    public boolean isPalindrome(int n) {
        // code here
        
        // negative numbers are not palindrome
        // if(n<0){
        //     return false;
        // }
        
        //Method 1
        
        int original_num=n;
        int rev=0;
        
        while(n!=0){
            
            int rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        
        return rev==original_num;
    }
}