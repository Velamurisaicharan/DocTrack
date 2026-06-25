public class BTree {
    private int T; // Minimum degree

    public class Node {
        int n;
        Document[] key;
        Node[] child;
        boolean leaf;

        public Node(int t, boolean leaf) {
            this.leaf = leaf;
            this.key = new Document[2 * t - 1];
            this.child = new Node[2 * t];
            this.n = 0;
        }

        public void traverse() {
            int i;
            for (i = 0; i < n; i++) {
                if (!leaf)
                    child[i].traverse();
                System.out.println(key[i]);
            }
            if (!leaf)
                child[i].traverse();
        }

        public Document search(int k) {
            int i = 0;
            while (i < n && k > key[i].getDocId())
                i++;
            if (i < n && key[i].getDocId() == k)
                return key[i];
            if (leaf)
                return null;
            return child[i].search(k);
        }

        public void insertNonFull(Document k) {
            int i = n - 1;
            if (leaf) {
                while (i >= 0 && key[i].getDocId() > k.getDocId()) {
                    key[i + 1] = key[i];
                    i--;
                }
                key[i + 1] = k;
                n = n + 1;
            } else {
                while (i >= 0 && key[i].getDocId() > k.getDocId())
                    i--;
                if (child[i + 1].n == 2 * T - 1) {
                    splitChild(i + 1, child[i + 1]);
                    if (key[i + 1].getDocId() < k.getDocId())
                        i++;
                }
                child[i + 1].insertNonFull(k);
            }
        }

        public void splitChild(int i, Node y) {
            Node z = new Node(y.key.length / 2 + 1, y.leaf); // T = y.key.length / 2 + 1 roughly
            int t = T;
            z.n = t - 1;
            for (int j = 0; j < t - 1; j++)
                z.key[j] = y.key[j + t];
            if (!y.leaf) {
                for (int j = 0; j < t; j++)
                    z.child[j] = y.child[j + t];
            }
            y.n = t - 1;
            for (int j = n; j >= i + 1; j--)
                child[j + 1] = child[j];
            child[i + 1] = z;
            for (int j = n - 1; j >= i; j--)
                key[j + 1] = key[j];
            key[i] = y.key[t - 1];
            n = n + 1;
        }
    }

    private Node root;

    public BTree(int t) {
        this.T = t;
        root = null;
    }

    public void traverse() {
        if (root != null) {
            System.out.println("B-Tree Traversal:");
            root.traverse();
        } else {
            System.out.println("B-Tree is empty.");
        }
    }

    public Document search(int k) {
        return (root == null) ? null : root.search(k);
    }

    public void insert(Document k) {
        if (root == null) {
            root = new Node(T, true);
            root.key[0] = k;
            root.n = 1;
        } else {
            if (root.n == 2 * T - 1) {
                Node s = new Node(T, false);
                s.child[0] = root;
                s.splitChild(0, root);
                int i = 0;
                if (s.key[0].getDocId() < k.getDocId())
                    i++;
                s.child[i].insertNonFull(k);
                root = s;
            } else {
                root.insertNonFull(k);
            }
        }
    }
}
