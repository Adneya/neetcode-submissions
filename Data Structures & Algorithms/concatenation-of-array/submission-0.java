class Solution {
    public int[] getConcatenation(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int[] arr=new int[nums.length+nums.length];
        int index=0;
        for(int n:nums)
        {
            arr[index++]=n;
        }
        for(int n:nums)
        {
            arr[index++]=n;
        }
      return arr;
    }
}