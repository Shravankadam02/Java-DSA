class Solution {
    public int maxNumberOfBalloons(String text) {
        int n = text.length();

        HashMap<Character, Integer> need = new HashMap<>();

        need.put('b', 1);
        need.put('a', 1);
        need.put('l', 2);
        need.put('o', 2);
        need.put('n', 1);

        HashMap<Character, Integer> have = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char ch = text.charAt(i);

            have.put(ch, have.getOrDefault(ch, 0) + 1);
        }

        char[] chars = {'b', 'a', 'l', 'o', 'n'};

        int maxBalloons = Integer.MAX_VALUE;

        for (int i = 0; i < 5; i++) {

            char ch = chars[i];

            int available = have.getOrDefault(ch, 0);
            int required = need.get(ch);

            int possible = available / required;

            maxBalloons = Math.min(maxBalloons, possible);
        }

        return maxBalloons;
    }
}