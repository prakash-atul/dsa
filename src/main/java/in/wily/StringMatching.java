package in.wily;

import java.util.ArrayList;

public class StringMatching {
    static void main(String[] args) {
        String txt = "geeksforgeeks";
        String pattern = "geek";
        var sm = new StringMatching();
        System.out.println(sm.kmpSearch(pattern, txt));
    }

    // example: "abcabcababd"
    // i | len | status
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

    private int[] calculateLPS(String pattern) {
        int n = pattern.length();
        int[] lps = new int[n];
        int len = 0;
        int i = 1;

        while (i < n) {
            if(pattern.charAt(i) == pattern.charAt(len))
                lps[i++] = ++len;
            else {
                if(len != 0) len = lps[len - 1];
                else i++;
            }
        }

        return lps;
    }
}
