public class FenwickTree {
    private int[] BITree;
    private int n;

    public FenwickTree(int n) {
        this.n = n;
        BITree = new int[n + 1];
    }

    public void update(int index, int val) {
        index = index + 1; // 1-based indexing for BIT
        while (index <= n) {
            BITree[index] += val;
            index += index & (-index);
        }
    }

    public int getPrefixSum(int index) {
        int sum = 0;
        index = index + 1;
        while (index > 0) {
            sum += BITree[index];
            index -= index & (-index);
        }
        return sum;
    }

    public int getRangeSum(int left, int right) {
        return getPrefixSum(right) - getPrefixSum(left - 1);
    }
}
