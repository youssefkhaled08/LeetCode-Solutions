class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> indices = new ArrayList<>();
        Map<Character, Integer> freqTable = new HashMap<>();

        for(char c: p.toCharArray()){
            freqTable.put(c, freqTable.getOrDefault(c, 0) + 1);
        }

        int begin = 0;
        int end = 0;
        int anagramSize = p.length();
        int uniqueChars = freqTable.size();

        while(end < s.length()){
            char endChar = s.charAt(end);
            if(freqTable.containsKey(endChar)){
                freqTable.put(endChar, freqTable.get(endChar) - 1);
                if(freqTable.get(endChar) == 0) uniqueChars--;
            }
            end++;

            while(uniqueChars == 0){
                if(end - begin == anagramSize){
                    indices.add(begin);
                }

                char beginChar = s.charAt(begin);
                if(freqTable.containsKey(beginChar)){
                    freqTable.put(beginChar, freqTable.get(beginChar) + 1);
                    if(freqTable.get(beginChar) > 0) uniqueChars++;
                }

                begin++;
            }

        }
        return indices;
    }
}