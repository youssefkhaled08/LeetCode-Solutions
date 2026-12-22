class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> window = new HashSet<>();
        int begin = 0;
        int end = 0;

        while(end < nums.length){
            if(window.contains(nums[end]))
                return true;
            window.add(nums[end]);
            end++;
            if(end - begin > k){
                window.remove(nums[begin]);
                begin++;
            }
        }
        return false;
    }
}