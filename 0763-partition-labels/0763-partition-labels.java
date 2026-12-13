class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> answer = new ArrayList<>();
        
        Map<Character, Integer> lastAppearance = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            lastAppearance.put(s.charAt(i), i);
        }
        int start = 0, end = 0;
        for(int i = 0; i < s.length(); i++){
            end = Math.max(end, lastAppearance.get(s.charAt(i)));
            if (i == end){
                answer.add(end - start + 1);
                start = end + 1;
            }
        }

        return answer;
    }
}