class Solution {
    public int mostFreqEle(int[] arr) {
        // code here
      HashMap<Integer, Integer> freqMap = new HashMap<>();
             for (int i = 0; i < arr.length; i++) {
                 freqMap.put(arr[i], freqMap.getOrDefault(arr[i], 0) + 1);
             }
             // Step 2: Find the max frequency
             int maxFreq = 0;
             int maxEle = Integer.MIN_VALUE;
            for (Map.Entry<Integer,Integer>entry:freqMap.entrySet()){
                int num = entry.getKey();
                int freq = entry.getValue();
                if (freq>maxFreq){
                    maxFreq = freq;
                    maxEle = num;
                } else if (freq == maxFreq) {
                    maxEle = Math.max(maxEle,num);
                }
            }
            return maxEle;
    }
}