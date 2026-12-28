class Solution {
    public int mostFreqEle(int[] arr) {
        // code here
       
       HashMap<Integer,Integer> mp=new HashMap<>();
       
       for(int i=0;i<arr.length;i++){
           if(mp.containsKey(arr[i])){
               int frq=mp.get(arr[i]);
               mp.put(arr[i],frq+1);
           }
           else{
               mp.put(arr[i],1);
           }
       }
       
       
       int mx_frq=Integer.MIN_VALUE;
       int max_ele=0;
       for(int ele:mp.keySet()){
           int frq=mp.get(ele);
           if(frq>mx_frq){
               mx_frq=frq;
              max_ele=ele;
           }
           else if(frq==mx_frq){
               max_ele=Math.max(ele,max_ele);
           }
       }
       return max_ele;
    }
}