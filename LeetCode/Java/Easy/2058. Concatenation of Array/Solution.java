//general my own method
// class Solution {
//     public int[] getConcatenation(int[] nums) {
//         int n=nums.length;
//         int p=0;
//         int[] ans = new int[2*n];
//         for (int i = 0; i < ans.length; i++) {
//             if (i<n) {
//                 ans[i]=nums[i];
//             } else {
//                 ans[i]=nums[p];
//                 p++;
//             }
//         }
//         return ans;
//     }
// }
// actual solution for rapid filling(two loop)
class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans=new int[2 * n];
        for (int i = 0; i < n; i++) {
            ans[i]=nums[i];
            ans[i+n]=nums[i];
        }
        return ans;
    }
}
