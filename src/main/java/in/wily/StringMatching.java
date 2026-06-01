package in.wily;

import java.util.*;

public class StringMatching {
    static void main(String[] args) {
        var test = new TestCase();
        test.testRepeatedStringMatch();
    }

    // example: "abcabcababd"
    // i | len | status
    // https://www.geeksforgeeks.org/problems/search-pattern0205/1
    public ArrayList<Integer> kmpSearch(String text, String pattern) {
        int m = text.length();
        int n = pattern.length();
        int[] lps = calculateLPS(pattern);
        var ans = new ArrayList<Integer>();

        int i = 0;
        int j = 0;
        while (i < m) {
            if(text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;

                if (j == n) {
                    ans.add(i - j);
                    j = lps[j - 1];
                }
            }
            else {
                if(j != 0) j = lps[j - 1];
                else i++;
            }
        }

        return ans;
    }

    // https://leetcode.com/problems/longest-happy-prefix/description/
    public String longestPrefix(String s) {
        int n = s.length();
        var lps = calculateLPS(s);
        return s.substring(0, lps[n-1]);
    }

    // https://leetcode.com/problems/repeated-string-match/description/
    public int repeatedStringMatch(String a, String b) {
        int m = a.length();
        int n = b.length();
        // one m in start and another m in end
        int safeBound = n + (2 * m);

        int i = 0;
        int j = 0;
        var lps = calculateLPS(b);

        while(i < safeBound) {
            if(a.charAt(i % m) == b.charAt(j)) {
                i++;
                j++;
                if(j == n) return Math.ceilDiv(i, m);
            }
            else {
                if(j == 0) i++;
                else j = lps[j - 1];
            }
        }

        return -1;
    }

    public int[] calculateLPS(String pattern) {
        int n = pattern.length();
        int[] lps = new int[n];
        int len = 0;
        int i = 1;

        while(i < n) {
            if(pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            }
            else {
                if(len == 0) i++;
                else len = lps[len - 1];
            }
        }

        return lps;
    }
}
