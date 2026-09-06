class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hm=new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            int cmpl=target-nums[i];
            if(hm.containsKey(cmpl)) {
                return new int[]{hm.get(cmpl),i};
            }
            hm.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
}
