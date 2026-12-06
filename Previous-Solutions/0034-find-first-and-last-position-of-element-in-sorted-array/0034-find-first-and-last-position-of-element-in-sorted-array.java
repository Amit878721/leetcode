class Solution {
    public int[] searchRange(int[] nums, int target) {
        int s = 0, e = nums.length - 1, m;
        int[] a = {-1, -1};

        while (s <= e) {
            m = (s + e) / 2;
            if (target == nums[m]) {
                if (m == 0 || nums[m] > nums[m - 1]) {
                    a[0] = m;
                    break;
                } else {
                    e = m - 1;
                }
            } else if (target < nums[m]) e = m - 1;
            else s = m + 1;
        }

        s = 0; e = nums.length - 1;
        while (s <= e) {
            m = (s + e) / 2;
            if (target == nums[m]) {
                if (m == nums.length - 1 || nums[m] < nums[m + 1]) {
                    a[1] = m;
                    break;
                } else {
                    s = m + 1;
                }
            } else if (target < nums[m]) e = m - 1;
            else s = m + 1;
        }

        return a;
    }
}
