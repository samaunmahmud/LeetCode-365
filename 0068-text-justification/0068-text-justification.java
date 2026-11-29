import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int n = words.length;
        int i = 0;

        while (i < n) {
            int j = i;
            int wordChars = 0;

            while (j < n && wordChars + words[j].length() + (j - i) <= maxWidth) {
                wordChars += words[j].length();
                j++;
            }

            int numWords = j - i;
            int totalSpaces = maxWidth - wordChars;
            StringBuilder line = new StringBuilder(maxWidth);

            if (j == n || numWords == 1) {
                for (int k = i; k < j; k++) {
                    if (k > i) {
                        line.append(' ');
                    }
                    line.append(words[k]);
                }
                while (line.length() < maxWidth) {
                    line.append(' ');
                }
            } else {
                int numGaps = numWords - 1;
                int baseSpaces = totalSpaces / numGaps;
                int extraSpaces = totalSpaces % numGaps;

                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        int spaces = baseSpaces + ((k - i) < extraSpaces ? 1 : 0);
                        for (int s = 0; s < spaces; s++) {
                            line.append(' ');
                        }
                    }
                }
            }

            result.add(line.toString());
            i = j;
        }

        return result;
    }
}
