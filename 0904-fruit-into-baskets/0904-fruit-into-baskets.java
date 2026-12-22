class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> windowFreq = new HashMap<>();
        int begin = 0;
        int end = 0;
        int maxLen = 0;

        while(end < fruits.length){
            int endFruit = fruits[end];
            windowFreq.put(endFruit, windowFreq.getOrDefault(endFruit, 0) + 1);
            end++;

            while(windowFreq.size() > 2){
                int beginFruit = fruits[begin];
                windowFreq.put(beginFruit, windowFreq.get(beginFruit) - 1);
                if(windowFreq.get(beginFruit) == 0) windowFreq.remove(beginFruit);
                begin++;
            }
            maxLen = Math.max(maxLen, end - begin);
        }
        return maxLen;
    }
}