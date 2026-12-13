
import java.util.*;

class Solution {

    static void getAllSubsequences(String s, int index,
                                   StringBuilder output,
                                   List<String> ans) {

        // Base case
        if (index >= s.length()) {

            // Subsequence is ready
            String subsequence = output.toString();
            ans.add(subsequence);

            return;
        }

        // Get the current character
        char ch = s.charAt(index);

        // 1. INCLUDE
        output.append(ch);

        getAllSubsequences(s, index + 1, output, ans);

        // 2. EXCLUDE
        output.deleteCharAt(output.length() - 1);

        getAllSubsequences(s, index + 1, output, ans);
    }

    public List<String> powerSet(String s) {

        List<String> ans = new ArrayList<>();
        StringBuilder output = new StringBuilder();

        int index = 0;

        getAllSubsequences(s, index, output, ans);

        Collections.sort(ans);

        return ans;
    }
}
