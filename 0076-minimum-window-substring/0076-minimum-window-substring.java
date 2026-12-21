class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> freqTable = new HashMap<>();
        for(Character c: t.toCharArray()){
            freqTable.put(c, freqTable.getOrDefault(c, 0) + 1);
        }

        int begin = 0;
        int end = 0;
        int answerStart = 0;
        int len = Integer.MAX_VALUE;
        int uniqueChars = freqTable.size();


        while(end < s.length()){
            char endChar = s.charAt(end);
            if(freqTable.containsKey(endChar)){
                freqTable.put(endChar, freqTable.get(endChar) - 1);
                if(freqTable.get(endChar) == 0) uniqueChars--;
            }
            end++;

            while(uniqueChars == 0){
                if(end - begin < len){
                    len = end - begin;
                    answerStart = begin;
                }

                char beginChar = s.charAt(begin);
                if(freqTable.containsKey(beginChar)){
                    freqTable.put(beginChar, freqTable.get(beginChar) + 1);
                    if(freqTable.get(beginChar) > 0) uniqueChars++;
                }
                begin++;
            }

        }
        return len == Integer.MAX_VALUE ? "" : s.substring(answerStart, answerStart + len);
    }
}