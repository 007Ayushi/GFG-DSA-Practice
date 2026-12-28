class Solution {
    public int findDiff(int[] arr) {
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
      int mn_frq=Integer.MAX_VALUE;
      
      for(int ele:mp.keySet()){
            int frq=mp.get(ele);
            if(frq>mx_frq){
                mx_frq=frq;
            } 
      }
      
      for(int ele:mp.keySet()){
          int frq=mp.get(ele);
          if(frq<mn_frq){
              mn_frq=frq;
          }
      }
      return mx_frq-mn_frq;
    }
}