package in.wily;

public class TestCase {
    public void testRepeatedStringMatch(){
        String[] a = {"abcd", "a", "abc", "abcabcabcabc"};
        String[] b = {"cdabcdab", "aa", "dabcd", "abac"};
        int[] ans = {3, 2, -1, -1 };

        var sm = new StringMatching();
        for(int i = 0; i < a.length; i++){
            int temp = sm.repeatedStringMatch(a[i], b[i]);
            if(ans[i] != temp) System.out.println("Test Failed");
            else System.out.println("Test Passed");
            System.out.printf("Expected: %d\nOutput: %d\n\n", ans[i], temp);
        }
    }
}
