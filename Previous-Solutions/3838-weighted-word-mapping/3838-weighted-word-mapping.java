class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            int sum = 0;
            // har character ka weight add karo
            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);
                int index = ch - 'a'; // 'a' -> 0, 'b' -> 1, ...
                sum += weights[index];
            }

            // modulo 26
            int mod = sum % 26;

            // reverse alphabetical mapping: 0 -> 'z', 1 -> 'y', ..., 25 -> 'a'
            char mappedChar = (char) ('z' - mod);

            result.append(mappedChar);
        }

        return result.toString();
    }
}
