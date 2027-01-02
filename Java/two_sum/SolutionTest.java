import java.util.Arrays;

class SolutionTest {
    private static boolean failed = false;

    public static void main(String[] args) {
        check(new int[] {2, 7, 11, 15}, 9, new int[] {0, 1});
        check(new int[] {3, 2, 4}, 6, new int[] {1, 2});
        check(new int[] {3, 3}, 6, new int[] {0, 1});
        System.exit(failed ? 1 : 0);
    }

    private static void check(int[] nums, int target, int[] want) {
        String input = "twoSum(" + Arrays.toString(nums) + ", " + target + ")";
        int[] got = new Solution().twoSum(nums, target);
        Arrays.sort(got); // The indices can be returned in any order.
        if (Arrays.equals(got, want)) {
            System.out.println("PASS " + input);
        } else {
            System.out.println("FAIL " + input + " = " + Arrays.toString(got) + ", want " + Arrays.toString(want));
            failed = true;
        }
    }
}
