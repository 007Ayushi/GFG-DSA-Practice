class Solution {
    public int[] countOddEven(int[] arr) {
        // Code here

        int []ans=new int[2];
        int odd=0;
        int even=0;

        for(int num:arr){
            if(num%2!=0){
                odd++;
            }
            else{
                even++;
            }
        }
        ans[0]=odd;
        ans[1]=even;

        return ans;
    }
}