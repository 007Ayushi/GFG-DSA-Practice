class Solution {
    public int mostFreqEle(int[] arr) {
        // code here
       
       int n=arr.length;
       int min=Integer.MAX_VALUE;
       int max=Integer.MIN_VALUE;
       
       for(int i=0;i<arr.length;i++){
           min=Math.min(arr[i],min);
           max=Math.max(arr[i],max);
       }
       
       int []frq=new int[max-min+1];
       
       
       int mx_frq=0;
       int max_ele=Integer.MIN_VALUE;
       for(int i=0;i<arr.length;i++){
           frq[arr[i]-min]++;
       }
       
       //find the most frequent element
       for(int i=0;i<frq.length;i++){
           
           if(frq[i]>mx_frq){
               mx_frq=frq[i];
               max_ele=i+min;   
           }
           else if(frq[i]==mx_frq){
               max_ele=Math.max(max_ele,i+min);
           }
       }
       
       return max_ele;
    }
}