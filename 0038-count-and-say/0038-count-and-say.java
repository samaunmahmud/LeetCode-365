class Solution {
    public String countAndSay(int n) {
        String current = "1";

        for (int step = 2; step <= n; step++) {
            StringBuilder next = new StringBuilder();
            int i = 0;
            int len = current.length();

            while (i < len) {
                char c = current.charAt(i);
                int count = 1;

                while (i + count < len && current.charAt(i + count) == c) {
                    count++;
                }

                next.append(count).append(c);
                i += count;
            }

            current = next.toString();
        }

        return current;
    }
}