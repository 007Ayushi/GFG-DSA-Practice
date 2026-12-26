class Solution {
    public int reverseDigits(int n) {
        // code here
        
        long num=Math.abs((long)n);
        
        
        if(num==0){
            return 0;
        }
        
        int rev=0;
        
        while(num!=0){
            
            int rem=(int)num%10;
            rev=rev*10+rem;
            num=num/10;
        }
        return rev;
        
    }
}