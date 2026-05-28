class SegmentTree {

    int[] tree;
    int n;

    SegmentTree(int[] arr) {

        n = arr.length;

        tree = new int[4 * n];

        buildTree(arr, 0, 0, n - 1);
    }

    // Build Segment Tree
    void buildTree(int[] arr, int node,
                   int start, int end) {

        if (start == end) {

            tree[node] = arr[start];
        }

        else {

            int mid = (start + end) / 2;

            buildTree(arr,
                    2 * node + 1,
                    start,
                    mid);

            buildTree(arr,
                    2 * node + 2,
                    mid + 1,
                    end);

            tree[node] =
                    tree[2 * node + 1]
                    + tree[2 * node + 2];
        }
    }

    // Range Sum Query
    int rangeQuery(int node,
                   int start,
                   int end,
                   int l,
                   int r) {

        // No Overlap
        if (r < start || end < l)
            return 0;

        // Complete Overlap
        if (l <= start && end <= r)
            return tree[node];

        // Partial Overlap
        int mid = (start + end) / 2;

        int leftSum = rangeQuery(
                2 * node + 1,
                start,
                mid,
                l,
                r
        );

        int rightSum = rangeQuery(
                2 * node + 2,
                mid + 1,
                end,
                l,
                r
        );

        return leftSum + rightSum;
    }

    // Update Stock Price
    void update(int node,
                int start,
                int end,
                int idx,
                int val) {

        if (start == end) {

            tree[node] = val;
        }

        else {

            int mid = (start + end) / 2;

            if (idx <= mid)

                update(
                        2 * node + 1,
                        start,
                        mid,
                        idx,
                        val
                );

            else

                update(
                        2 * node + 2,
                        mid + 1,
                        end,
                        idx,
                        val
                );

            tree[node] =
                    tree[2 * node + 1]
                    + tree[2 * node + 2];
        }
    }
}

public class StockSegmentTree {

    public static void main(String[] args) {

        int stockPrices[] = {
                100, 200, 150,
                300, 250, 400,
                350
        };

        SegmentTree st =
                new SegmentTree(stockPrices);

        System.out.println(
                "Total Stock Value from Day 2 to Day 5:"
        );

        System.out.println(
                st.rangeQuery(
                        0,
                        0,
                        stockPrices.length - 1,
                        1,
                        4
                )
        );

        // Update Stock Price
        st.update(
                0,
                0,
                stockPrices.length - 1,
                3,
                500
        );

        System.out.println(
                "\nAfter Updating Day 4 Stock Price:"
        );

        System.out.println(
                st.rangeQuery(
                        0,
                        0,
                        stockPrices.length - 1,
                        1,
                        4
                )
        );
    }
}