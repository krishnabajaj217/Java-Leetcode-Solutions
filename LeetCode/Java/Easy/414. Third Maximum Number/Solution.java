// class Solution {
//     public int thirdMax(int[] nums) {
//         Arrays.sort(nums);
//         if(nums.length<=2){
            // return nums[nums.length-1]; //doesnt handle duplicates
//         }
//         return nums[nums.length-3];
//     }
// }
//one pass optimal approach
class Solution {
    public int thirdMax(int[] nums) {
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for(int num : nums) {

            if(num == first || num == second || num == third) {
                continue;
            }

            if(num > first) {
                third = second;
                second = first;
                first = num;
            }
            else if(num > second) {
                third = second;
                second = num;
            }
            else if(num > third) {
                third = num;
            }
        }
        return third == Long.MIN_VALUE ? (int)first : (int)third;
    }
}