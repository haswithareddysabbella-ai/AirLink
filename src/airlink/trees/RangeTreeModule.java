package airlink.trees;

public class RangeTreeModule {

    int[] bit;
    int n;

    public RangeTreeModule(int n) {
        this.n = n;
        bit = new int[n + 1];
    }

    public void update(int index, int value) {

        while (index <= n) {
            bit[index] += value;
            index += index & (-index);
        }
    }

    public int query(int index) {

        int sum = 0;

        while (index > 0) {
            sum += bit[index];
            index -= index & (-index);
        }

        return sum;
    }
}