class SolutionTest {
    private static boolean failed = false;

    public static void main(String[] args) {
        check("abcabcbb", 3);
        check("bbbbb", 1);
        check("pwwkew", 3);
        System.exit(failed ? 1 : 0);
    }

    private static void check(String s, int want) {
        String input = "lengthOfLongestSubstring(\"" + s + "\")";
        int got = new Solution().lengthOfLongestSubstring(s);
        if (got == want) {
            System.out.println("PASS " + input);
        } else {
            System.out.println("FAIL " + input + " = " + got + ", want " + want);
            failed = true;
        }
    }
}
