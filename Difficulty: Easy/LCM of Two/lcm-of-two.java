class Solution {
    public int lcm(int a, int b) {
        // code here
        int GCD=gcd(a,b);
        int ans=(a*b)/GCD;
        
        return ans;
    }

    public int gcd(int a,int b){
        
        while(a>0 && b>0){
            if(a>b)a=a%b;
            else b=b%a;
            
        }
        
        if(a==0)return b;
        else return a;
    }
}