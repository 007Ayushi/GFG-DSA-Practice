class Solution {
  public static int gcd(int a, int b) {
    // code here

    // a = Math.abs(a);
    // b = Math.abs(b);

    // if (a == 0 && b == 0) {
    //   return 0;
    // }

    // int min = Math.min(a, b);

    // if (min == 0) {
    //   return Math.max(a, b);
    // }
    // int max = 1;

    // for (int i = min; i >= 2; i--) {
    //   if (a % i == 0 && b % i == 0) {
    //     max = Math.max(max, i);
    //   }
    // }
    // return max;
    
    // Euclidean Algorithm
    
     while(a>0 && b>0){
         if(a>b)a=a%b;
         else b=b%a;
     }
     
     if(a==0){
         return b;
     }
     return a;
  }
}
