class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);
        
        Map<Integer,Integer> firstApperance = new HashMap<>();
        for(int i = 0; i < sortedNums.length; i++){
            if(firstApperance.containsKey(sortedNums[i]))
                continue;
            firstApperance.put(sortedNums[i], i);
        }

        for(int i = 0; i < nums.length; i++){
            nums[i] = firstApperance.get(nums[i]);
        }

        return nums;
    }
}