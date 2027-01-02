import java.util.Arrays;

class SolutionTest {
    private static boolean failed = false;

    public static void main(String[] args) {
        check(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}, 49);
        check(new int[] {1, 1}, 1);
        System.exit(failed ? 1 : 0);
    }

    private static void check(int[] height, int want) {
        String input = "maxArea(" + Arrays.toString(height) + ")";
        int got = new Solution().maxArea(height);
        if (got == want) {
            System.out.println("PASS " + input);
        } else {
            System.out.println("FAIL " + input + " = " + got + ", want " + want);
            failed = true;
        }
    }
}
