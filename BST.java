public class BST {
    class Node {
        Document data;
        Node left, right;

        public Node(Document data) {
            this.data = data;
            left = right = null;
        }
    }

    private Node root;

    public BST() {
        root = null;
    }

    public void insert(Document doc) {
        root = insertRec(root, doc);
    }

    private Node insertRec(Node root, Document doc) {
        if (root == null) {
            root = new Node(doc);
            return root;
        }
        if (doc.getDocId() < root.data.getDocId())
            root.left = insertRec(root.left, doc);
        else if (doc.getDocId() > root.data.getDocId())
            root.right = insertRec(root.right, doc);
        return root;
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
            if (root.left == null) return root.right;
            else if (root.right == null) return root.left;

            root.data = minValue(root.right);
            root.right = deleteRec(root.right, root.data.getDocId());
        }
        return root;
    }

    private Document minValue(Node root) {
        Document minv = root.data;
        while (root.left != null) {
            minv = root.left.data;
            root = root.left;
        }
        return minv;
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
        System.out.println("BST Inorder Traversal:");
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

    public void preorder() {
        System.out.println("BST Preorder Traversal:");
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node root) {
        if (root != null) {
            System.out.println(root.data);
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }

    public void postorder() {
        System.out.println("BST Postorder Traversal:");
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node root) {
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.println(root.data);
        }
    }
}
