class Solution {
    public int minMaxGame(int[] nums) {
        //just follow algo,in new array if even index(0,2.. then take first pair 0,1 from nums else for odd(1,3...) take next pair like 2,3 )
        while (nums.length>1){
            int n = nums.length;
            int[] newNums = new int[n / 2];
            for (int i=0;i<n/2;i++) {

                if (i % 2 == 0) {
                    newNums[i]=Math.min(nums[2 * i], nums[2 * i + 1]);
                } 
                else {
                    newNums[i]=Math.max(nums[2 * i], nums[2 * i + 1]);
                }
            }
            nums=newNums;
        }
        return nums[0];
    }
}