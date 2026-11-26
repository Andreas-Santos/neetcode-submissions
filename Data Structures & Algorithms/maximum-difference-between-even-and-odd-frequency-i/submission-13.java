class Solution {
    public int maxDifference(String s) {
        
        int odd = 0; // max odd
        int even = Integer.MAX_VALUE; // min even

        Map<Character, Integer> freq = new HashMap<>();

        for(char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for(Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if(entry.getValue() % 2 != 0) {
                odd = Math.max(odd, entry.getValue());
            }
            else {
                even = Math.min(even, entry.getValue());
            }
        }

        System.out.println("Odd: " + odd);
        System.out.println("Even: " + even);

        return odd - even;
    }
}