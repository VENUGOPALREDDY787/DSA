class Solution {
    public long subArrayRanges(int[] nums) {
        long total = 0;
        int n = nums.length;
        for(int i = 0;i<n;i++){
            int small = nums[i];
            int large = nums[i];
            for(int j = i;j<n;j++){
                small = Math.min(small,nums[j]);
                large = Math.max(large,nums[j]);
                total += (long)large-small;
            }
        }
        return total;
    }
}