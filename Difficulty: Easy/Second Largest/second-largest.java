class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        // 1st Approach 
        
        int smx=Integer.MIN_VALUE;
        int mx=Integer.MIN_VALUE;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]>mx){
                mx=arr[i];
            }
        }
        
        for(int i=0;i<arr.length;i++){
            if(mx!=arr[i] && arr[i]>smx){
                smx=arr[i];
            }
        }
        return smx==Integer.MIN_VALUE?-1:smx;
    }
}