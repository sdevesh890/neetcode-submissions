class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int majorityLimit = nums.length/2;
        for(int n:nums)
        {
            map.put(n,map.getOrDefault(n,0)+1);
        }

        for(Integer n:map.keySet())
        {
            if(map.get(n)>majorityLimit)
            return n;
        }

        return -1;
    }
}