// LeetCode 278: First Bad Version | Time O(log n), Space O(1)
// isBadVersion() comes from LeetCode's VersionControl class.
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1;
        int high = n;
        while (low < high) {
            int mid = low + (high - low) / 2; // avoids int overflow
            if (isBadVersion(mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}
