class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> indices = new ArrayList<>();

        Map<String, Integer> wordCount = new HashMap<>();

        for(String word : words){
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        int wordLen = words[0].length();
        int totalLen = words.length * wordLen;

        for(int offset = 0; offset < wordLen; offset++){
            Map<String, Integer> need = new HashMap<>(wordCount);
            int missingWords = need.size();
            int begin = offset;
            int end = offset;

            while(end + wordLen <= s.length()){
                String endWord = s.substring(end, end + wordLen);
                if(need.containsKey(endWord)){
                    need.put(endWord, need.get(endWord) - 1);
                    if(need.get(endWord) == 0) missingWords--;
                }
                end += wordLen;

                while(missingWords == 0){
                    if(end - begin == totalLen){
                        indices.add(begin);
                    }

                    String beginWord = s.substring(begin, begin + wordLen);
                    if(need.containsKey(beginWord)){
                        need.put(beginWord, need.get(beginWord) + 1);
                        if(need.get(beginWord) > 0) missingWords++;
                    }
                    begin += wordLen;
                }

            }
        }
        return indices;
    }
}