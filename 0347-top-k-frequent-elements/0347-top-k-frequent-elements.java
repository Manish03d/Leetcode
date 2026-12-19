class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int [] ans=new int[k];
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for (int i = 0; i < k; i++) {
            int maxCount = -1;
            int maxKey = 0;

            for (int key : map.keySet()) {
                int count = map.get(key);
                if (count > maxCount) {
                    maxCount = count;
                    maxKey = key;
                }
            }
            ans[i] = maxKey;
            map.remove(maxKey);
        }
        return ans;
    }
}