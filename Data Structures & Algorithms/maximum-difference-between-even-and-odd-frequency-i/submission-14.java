class Solution {
    public int maxDifference(String s) {
        
        int maxOdd = 0; // max odd
        int minEven = Integer.MAX_VALUE; // min even

        Map<Character, Integer> freq = new HashMap<>();

        for(char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for(Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if(entry.getValue() % 2 != 0) {
                maxOdd = Math.max(maxOdd, entry.getValue());
            }
            else {
                minEven = Math.min(minEven, entry.getValue());
            }
        }

        return maxOdd - minEven;
    }
}