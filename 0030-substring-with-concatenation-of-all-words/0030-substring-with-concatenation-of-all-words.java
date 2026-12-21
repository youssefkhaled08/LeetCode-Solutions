class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> indices = new ArrayList<>();

        Map<String, Integer> freqTable = new HashMap<>();

        for(String word: words){
            freqTable.put(word, freqTable.getOrDefault(word, 0) + 1);
        }

        int begin = 0;
        int end = 0;
        int wordLen = words[0].length();
        int totalLen = words.length * words[0].length();
        int uniqueWords = freqTable.size();

        for(int i = 0; i < wordLen; i++){
            begin = i;
            end = i;
            uniqueWords = freqTable.size();
            Map<String, Integer> need = new HashMap<>(freqTable);
            while(end + wordLen <= s.length()){
                String currentWord = s.substring(end, end + wordLen);
                if(need.containsKey(currentWord)){
                    need.put(currentWord, need.get(currentWord) - 1);
                    if(need.get(currentWord) == 0) uniqueWords--;
                }
                end += wordLen;

                while(uniqueWords == 0){
                    if(end - begin == totalLen){
                        indices.add(begin);
                    }

                    String startWord = s.substring(begin, begin + wordLen);
                    if(need.containsKey(startWord)){
                        need.put(startWord, need.get(startWord) + 1);
                        if(need.get(startWord) > 0) uniqueWords++;
                    }
                    begin += wordLen;
                }

            }
        }
        return indices;
    }
}