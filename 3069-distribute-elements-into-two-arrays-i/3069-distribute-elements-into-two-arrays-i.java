

         
class Solution {
    public int[] resultArray(int[] nums) {
        int n = nums.length;

        int[] arr1 = new int[n];
        int[] arr2 = new int[n];

        int i = 1;
        int j = 1;

        arr1[0] = nums[0];
        arr2[0] = nums[1];

        for (int k = 2; k < n; k++) {
            if (arr1[i - 1] > arr2[j - 1]) {
                arr1[i] = nums[k];
                i++;
            } else {
                arr2[j] = nums[k];
                j++;
            }
        }

        int[] result = new int[n];

        for (int x = 0; x < i; x++) {
            result[x] = arr1[x];
        }

        for (int y = 0; y < j; y++) {
            result[i + y] = arr2[y];
        }

        return result;
    }
}

