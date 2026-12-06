class Solution {
    public int majorityElement(int[] nums) {
       HashMap<Integer,Integer> map=new HashMap<>();
        int maxCount = 0;
        int majority = 0;
       for(int n:nums)
       {
        map.put(n,map.getOrDefault(n,0)+1);
       }
       for(Map.Entry<Integer,Integer> ma:map.entrySet())
       {
        int key=ma.getKey();
        int val=ma.getValue();
        if (val > maxCount) {
                maxCount = val;
                majority = key;
            }
       }
       return majority;
    }
}