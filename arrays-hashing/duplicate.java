import java.util.HashSet;
import java.util.Arrays;

public class duplicate {
    public static void main(String[] args) {
        int[] nums = {1,2,3,3};
        int[] nums2 = {1,2,3,4};

        System.out.println("-- O(n) solution - using HashSets --");
        System.out.println(hasDuplicate(nums));
        System.out.println(hasDuplicate(nums2));
        System.out.println();

        System.out.println("-- O(n log n) solution - using Sorting --");
        System.out.println(sortVersion(nums));
        System.out.println(sortVersion(nums2));
    }

    public static boolean hasDuplicate(int[] nums) {
        // iterate through nums n times.

        HashSet<Integer> set = new HashSet<Integer>();

        for (int i = 0; i < nums.length; i++) {
            // add returns false if it cant add the element...
            // can only happen when there is duplicate
            if (!set.add(nums[i])) {
                return true;
            }
        }
        return false;
    }

    // n log n solution... 
    public static boolean sortVersion(int[] nums) {
        // apply quick sort on it
        Arrays.sort(nums);

        // then check for adjacency
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i+1]) {
                return true;
            }
        }
        return false;
    }
}