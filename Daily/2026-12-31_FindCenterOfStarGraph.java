// LeetCode 1791: Find Center of Star Graph | Time O(1), Space O(1)
// The center is in every edge, so it is the node shared by the first two.
class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];
        return (a == edges[1][0] || a == edges[1][1]) ? a : b;
    }
}
