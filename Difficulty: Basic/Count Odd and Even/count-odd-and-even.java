class Solution {
    public int[] countOddEven(int[] arr) {
        // Code here
        int odd=0,even=0;
        
        for(int i=0;i<arr.length;i++){
            
            if(arr[i]%2!=0){
                odd++;
            }
            else{
                even++;
            }
        }
        
        int []ans=new int[2];
        ans[0]=odd;
        ans[1]=even;
        
        return ans;
    }
}