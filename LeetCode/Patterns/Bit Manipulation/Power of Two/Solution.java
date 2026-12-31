class Solution {
    public boolean isPowerOfTwo(int n) {
        if((nn & (n-1))==0){
            return true;
        }
        return false;
    }
}