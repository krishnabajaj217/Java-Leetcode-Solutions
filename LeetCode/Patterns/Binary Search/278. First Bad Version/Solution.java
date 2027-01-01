/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left=1;
        int right=n;
        while(left<right) {
            int mid=left+(right-left)/2;
            if (isBadVersion(mid)){
                right=mid;      // here,mid could be the first bad version, so keep it
            } else {
                left=mid+1;   // mid is good, so the first bad version is after mid
            }
        }

        return left; // left == right, pointing to the first bad version
    }
}