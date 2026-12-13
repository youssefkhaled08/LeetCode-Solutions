class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> answer = new ArrayList<>();
        
        int[] lastAppearance = new int[26];
        for(int i = 0; i < s.length(); i++){
            lastAppearance[s.charAt(i) - 'a'] = i;
        }
        int start = 0, end = 0;
        for(int i = 0; i < s.length(); i++){
            end = Math.max(end, lastAppearance[s.charAt(i) - 'a']);
            if (i == end){
                answer.add(end - start + 1);
                start = end + 1;
            }
        }

        return answer;
    }
}