class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> found = new HashSet<>();
        for (int num : nums1) {
            found.add(num);
        }

        List<Integer> answer = new ArrayList<>();
        for (int num : nums2) {
            if (found.remove(num)) {
                answer.add(num);
            }
        }
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}