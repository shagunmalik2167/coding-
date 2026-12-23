
class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];
        int score = 0;

        for (int i = 0; i < word.length(); i++) {
            freq[word.charAt(i) - 'a']++;
        }

        for (int i = 0; i < chars.length(); i++) {
            int index = chars.charAt(i) - 'a';

            score += Math.min(freq[index], limits[i]);
        }

        return score;
    }
}
