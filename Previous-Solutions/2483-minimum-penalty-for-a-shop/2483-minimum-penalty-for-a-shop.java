class Solution {
    public int bestClosingTime(String customers) {
        int y = 0;
        for (int i = 0; i < customers.length(); i++) {
            if (customers.charAt(i) == 'Y') {
                y++;
            }
        }
        int n = 0;
        int minPenalty = y;
        int answer = 0;
        for (int i = 0; i < customers.length(); i++) {
            if (customers.charAt(i) == 'Y') {
                y--;
            } else {
                n++;
            }
            int penalty = n + y;

            if (penalty < minPenalty) {
                minPenalty = penalty;
                answer = i + 1;
            }
        }
        return answer;
    }
}