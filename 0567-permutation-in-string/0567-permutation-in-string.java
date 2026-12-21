class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character, Integer> freqTable = new HashMap<>();

        for(char c : s1.toCharArray()){
            freqTable.put(c, freqTable.getOrDefault(c, 0) + 1);
        }

        int begin = 0;
        int end = 0;
        int counter = freqTable.size();
        int windowSize = s1.length();

        while(end < s2.length()){
            char endChar = s2.charAt(end);
            if(freqTable.containsKey(endChar)){
                freqTable.put(endChar, freqTable.get(endChar) - 1);
                if(freqTable.get(endChar) == 0) counter--;
            }
            end++;

            while(counter == 0){
                if(end - begin == windowSize){
                    return true;
                }

                char beginChar = s2.charAt(begin);
                if(freqTable.containsKey(beginChar)){
                    freqTable.put(beginChar, freqTable.get(beginChar) + 1);
                    if(freqTable.get(beginChar) > 0) counter++;
                }
                begin++;
            }
        }
        return false;
    }
}