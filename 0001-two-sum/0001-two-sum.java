class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indcies = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            indcies.put(nums[i], i);
        }

        for(int i = 0; i < nums.length; i++){
            int complement = target - nums[i];
            if(indcies.containsKey(complement) && i != indcies.get(complement)){
                return new int[]{i, indcies.get(complement)};
            }
        }
        return null;
    }
}