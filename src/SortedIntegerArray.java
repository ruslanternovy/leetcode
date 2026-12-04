import java.util.Arrays;

public class SortedIntegerArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        for (int i = 0; i < n; i++) {
            nums1[m+i] = nums2[i];
        }
        Arrays.sort(nums1);

        return;
    }
    // improved merge
    public void mergeV1(int[] nums1, int m, int[] nums2, int n) {
        int r1 = m-1, r2 = n-1;
        for (int w = m + n - 1; w >= 0; w--) {
            if (r2 >= 0 && r1 >= 0) {
                nums1[w] = nums1[r1] > nums2[r2] ? nums1[r1--] : nums2[r2--];
            } else if (r1 >= 0) {
                nums1[w] = nums1[r1--];
            } else if (r2 >= 0) {
                nums1[w] = nums2[r2--];
            }
        }
        return;
    }

}
