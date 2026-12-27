class Solution {
    public int arraySum(int arr[]) {
        // code here
      //TC = O(N) and sc=O(1)
       int sum=0;
       for(int num:arr){
           sum+=num;
       }
       return sum;
    }
}
