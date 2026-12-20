
class Solution{
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for(int i=0;i<nums.length;i++) {
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            for(int j = i; j >= 0; j--) {
                if(nums[j]>max) {
                    max=nums[j];
                }
                if(nums[j]<min) {
                    min=nums[j];
                }
                sum +=(long)max-min;
            }
        }
        return sum;
    }
}
