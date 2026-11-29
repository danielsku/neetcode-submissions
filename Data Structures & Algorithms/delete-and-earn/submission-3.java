class Solution {
    int cache[];
    HashMap<Integer, Integer> val;
    List<Integer> uniqueNums;
    public int deleteAndEarn(int[] nums) {
        val = new HashMap<>();

        for(int num : nums) 
            val.put(num, val.getOrDefault(num, 0) + num);
        
        uniqueNums = new ArrayList<>(val.keySet());
        Collections.sort(uniqueNums);

        cache = new int[uniqueNums.size() + 1];
        Arrays.fill(cache, -1);

        return dp(0);

    }

    private int dp(int i){
        if(i >= uniqueNums.size()) return 0;
        if(cache[i] != -1) return cache[i];

        int res = val.get(uniqueNums.get(i));
        if(i + 1 < uniqueNums.size() && uniqueNums.get(i) + 1 == uniqueNums.get(i + 1)){
            res += dp(i + 2);
        } else {
            res += dp(i + 1);
        }

        res = Math.max(res, dp(i + 1));
        cache[i] = res;
        return res;
    }
}
