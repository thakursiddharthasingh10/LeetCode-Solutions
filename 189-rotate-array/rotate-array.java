
class Solution {
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        k = k % n;

        // Store last k elements
        int[] temp = Arrays.copyOfRange(nums, n-k, n);

        // Shift elements towards right
        for (int i = n-k-1; i >= 0; i--) {
            nums[i+k] = nums[i];
        }

        // Put back temp elements
        for (int i = 0; i < k; i++) {
            nums[i] = temp[i];
        }
    }
}
