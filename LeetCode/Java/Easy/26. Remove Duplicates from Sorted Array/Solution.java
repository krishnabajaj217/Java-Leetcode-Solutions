
class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int[] temp=new int[nums.length];
        temp[0]=nums[0];
        int k=1;
        for (int i=1;i<nums.length; i++) {
            if (temp[k-1]!=nums[i]) {
                temp[k]=nums[i];
                k++;
            }
        }
        for(int i=0;i<k;i++) {
            nums[i]=temp[i];
        }

        return k;
    }
}
