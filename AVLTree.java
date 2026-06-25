public class AVLTree {
    class Node {
        Document data;
        int height;
        Node left, right;

        Node(Document d) {
            data = d;
            height = 1;
        }
    }

    private Node root;

    private int height(Node N) {
        if (N == null) return 0;
        return N.height;
    }

    private int max(int a, int b) {
        return (a > b) ? a : b;
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    private int getBalance(Node N) {
        if (N == null) return 0;
        return height(N.left) - height(N.right);
    }

    public void insert(Document doc) {
        root = insertRec(root, doc);
    }

    private Node insertRec(Node node, Document doc) {
        if (node == null)
            return (new Node(doc));

        if (doc.getDocId() < node.data.getDocId())
            node.left = insertRec(node.left, doc);
        else if (doc.getDocId() > node.data.getDocId())
            node.right = insertRec(node.right, doc);
        else
            return node; // Duplicate IDs not allowed

        node.height = 1 + max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // Left Left Case
        if (balance > 1 && doc.getDocId() < node.left.data.getDocId())
            return rightRotate(node);

        // Right Right Case
        if (balance < -1 && doc.getDocId() > node.right.data.getDocId())
            return leftRotate(node);

        // Left Right Case
        if (balance > 1 && doc.getDocId() > node.left.data.getDocId()) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left Case
        if (balance < -1 && doc.getDocId() < node.right.data.getDocId()) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null)
            current = current.left;
        return current;
    }

    public void delete(int docId) {
        root = deleteRec(root, docId);
    }

    private Node deleteRec(Node root, int docId) {
        if (root == null) return root;

        if (docId < root.data.getDocId())
            root.left = deleteRec(root.left, docId);
        else if (docId > root.data.getDocId())
            root.right = deleteRec(root.right, docId);
        else {
            if ((root.left == null) || (root.right == null)) {
                Node temp = null;
                if (temp == root.left)
                    temp = root.right;
                else
                    temp = root.left;

                if (temp == null) {
                    temp = root;
                    root = null;
                } else
                    root = temp; 
            } else {
                Node temp = minValueNode(root.right);
                root.data = temp.data;
                root.right = deleteRec(root.right, temp.data.getDocId());
            }
        }

        if (root == null) return root;

        root.height = max(height(root.left), height(root.right)) + 1;
        int balance = getBalance(root);

        if (balance > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        if (balance < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    public Document search(int docId) {
        Node res = searchRec(root, docId);
        return res != null ? res.data : null;
    }

    private Node searchRec(Node root, int docId) {
        if (root == null || root.data.getDocId() == docId)
            return root;
        if (root.data.getDocId() > docId)
            return searchRec(root.left, docId);
        return searchRec(root.right, docId);
    }

    public void inorder() {
        System.out.println("AVL Tree Inorder Traversal:");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println(root.data);
            inorderRec(root.right);
        }
    }
}
