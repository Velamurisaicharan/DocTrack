import java.util.*;

public class Main {
    private static SystemManager manager = new SystemManager();
    private static Scanner scanner = new Scanner(System.in);
    
    // DSA Structures
    private static BST bst = new BST();
    private static AVLTree avlTree = new AVLTree();
    private static BTree bTree = new BTree(3);
    private static BPlusTree bPlusTree = new BPlusTree();
    
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("DocuTrack – Digital Document Management & Retrieval");
        System.out.println("==================================================");
        
        rebuildIndexes();

        boolean running = true;
        while (running) {
            if (manager.loggedInUser == null) {
                running = loginMenu();
            } else {
                mainMenu();
            }
        }
        System.out.println("Exiting DocuTrack. Goodbye!");
    }

    private static void rebuildIndexes() {
        // Build Trees with loaded data
        bst = new BST();
        avlTree = new AVLTree();
        bTree = new BTree(3);
        bPlusTree = new BPlusTree();

        for (Document doc : manager.getAllDocuments()) {
            bst.insert(doc);
            avlTree.insert(doc);
            bTree.insert(doc);
            bPlusTree.insert(doc);
        }
    }

    private static boolean loginMenu() {
        System.out.println("\n--- Login ---");
        System.out.print("Username: ");
        String user = scanner.nextLine();
        if (user.equalsIgnoreCase("exit")) return false;
        
        System.out.print("Password: ");
        String pass = scanner.nextLine();

        if (manager.login(user, pass)) {
            System.out.println("Login successful. Welcome " + manager.loggedInUser.getRole() + " " + user + "!");
            return true;
        } else {
            System.out.println("Invalid credentials. Type 'exit' in username to quit.");
            return true;
        }
    }

    private static void mainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Manage Documents");
        System.out.println("2. Tree Operations (CO1 - BST, AVL)");
        System.out.println("3. Multiway Tree Operations (CO2 - B-Tree, B+ Tree, Range Queries)");
        System.out.println("4. Graph Operations (CO3)");
        System.out.println("5. Shortest Path Algorithms (CO4)");
        System.out.println("6. Analytics (Segment Tree, Fenwick Tree)");
        System.out.println("7. Logout");
        System.out.print("Choice: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1: manageDocumentsMenu(); break;
                case 2: treeOperationsMenu(); break;
                case 3: multiwayTreeOperationsMenu(); break;
                case 4: graphOperationsMenu(); break;
                case 5: shortestPathMenu(); break;
                case 6: analyticsMenu(); break;
                case 7: manager.logout(); break;
                default: System.out.println("Invalid choice.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    private static void manageDocumentsMenu() {
        if (!manager.loggedInUser.isAdmin()) {
            System.out.println("Access Denied. Only Admins can manage documents.");
            return;
        }
        System.out.println("\n--- Manage Documents ---");
        System.out.println("1. Add Document\n2. Delete Document\n3. Update Document\n4. Search Document\n5. Display All");
        System.out.print("Choice: ");
        int c = Integer.parseInt(scanner.nextLine());
        switch (c) {
            case 1:
                System.out.print("Doc ID: "); int id = Integer.parseInt(scanner.nextLine());
                System.out.print("Title: "); String title = scanner.nextLine();
                System.out.print("Author: "); String author = scanner.nextLine();
                System.out.print("Category: "); String cat = scanner.nextLine();
                System.out.print("Size (MB): "); double size = Double.parseDouble(scanner.nextLine());
                Document newDoc = new Document(id, title, author, cat, size);
                manager.addDocument(newDoc);
                rebuildIndexes();
                System.out.println("Document Added.");
                break;
            case 2:
                System.out.print("Doc ID to delete: "); int did = Integer.parseInt(scanner.nextLine());
                manager.deleteDocument(did);
                rebuildIndexes();
                break;
            case 3:
                System.out.print("Doc ID to update: "); int uid = Integer.parseInt(scanner.nextLine());
                System.out.print("New Title: "); String nTitle = scanner.nextLine();
                System.out.print("New Author: "); String nAuthor = scanner.nextLine();
                System.out.print("New Category: "); String nCat = scanner.nextLine();
                manager.updateDocument(uid, nTitle, nAuthor, nCat);
                rebuildIndexes();
                break;
            case 4:
                System.out.print("Search Doc ID: "); int sid = Integer.parseInt(scanner.nextLine());
                Document sdoc = manager.getDocument(sid);
                if (sdoc != null) {
                    sdoc.incrementAccessCount(); // Analytics
                    System.out.println(sdoc);
                    manager.saveData();
                } else System.out.println("Not found.");
                break;
            case 5:
                for (Document d : manager.getAllDocuments()) System.out.println(d);
                break;
        }
    }

    private static void treeOperationsMenu() {
        System.out.println("\n--- Tree Operations ---");
        System.out.println("1. BST Inorder\n2. BST Preorder\n3. BST Postorder\n4. Search in BST\n5. AVL Tree Inorder\n6. Search in AVL Tree");
        System.out.print("Choice: ");
        int c = Integer.parseInt(scanner.nextLine());
        switch(c) {
            case 1: bst.inorder(); break;
            case 2: bst.preorder(); break;
            case 3: bst.postorder(); break;
            case 4: 
                System.out.print("Doc ID: ");
                Document d1 = bst.search(Integer.parseInt(scanner.nextLine()));
                System.out.println(d1 != null ? d1 : "Not Found");
                break;
            case 5: avlTree.inorder(); break;
            case 6:
                System.out.print("Doc ID: ");
                Document d2 = avlTree.search(Integer.parseInt(scanner.nextLine()));
                System.out.println(d2 != null ? d2 : "Not Found");
                break;
        }
    }

    private static void multiwayTreeOperationsMenu() {
        System.out.println("\n--- Multiway Tree Operations ---");
        System.out.println("1. B-Tree Traversal\n2. Search in B-Tree\n3. B+ Tree Display\n4. Range Query in B+ Tree (ID Start to ID End)");
        System.out.print("Choice: ");
        int c = Integer.parseInt(scanner.nextLine());
        switch(c) {
            case 1: bTree.traverse(); break;
            case 2:
                System.out.print("Doc ID: ");
                Document d = bTree.search(Integer.parseInt(scanner.nextLine()));
                System.out.println(d != null ? d : "Not Found");
                break;
            case 3: bPlusTree.display(); break;
            case 4:
                System.out.print("Start ID: "); int start = Integer.parseInt(scanner.nextLine());
                System.out.print("End ID: "); int end = Integer.parseInt(scanner.nextLine());
                List<Document> res = bPlusTree.rangeQuery(start, end);
                if(res.isEmpty()) System.out.println("No docs in range.");
                else for(Document doc : res) System.out.println(doc);
                break;
        }
    }

    private static void graphOperationsMenu() {
        System.out.println("\n--- Graph Operations ---");
        List<Document> allDocs = manager.getAllDocuments();
        if(allDocs.isEmpty()) { System.out.println("No documents."); return; }
        
        int maxId = 0;
        for(Document d : allDocs) if(d.getDocId() > maxId) maxId = d.getDocId();
        Graph graph = new Graph(maxId + 1, manager.documents);

        // Sample static edges (Simulating Citations)
        if(manager.documents.containsKey(1) && manager.documents.containsKey(2)) graph.addEdge(1, 2, 10);
        if(manager.documents.containsKey(2) && manager.documents.containsKey(3)) graph.addEdge(2, 3, 15);
        if(manager.documents.containsKey(3) && manager.documents.containsKey(1)) graph.addEdge(3, 1, 20);
        if(manager.documents.containsKey(1) && manager.documents.containsKey(4)) graph.addEdge(1, 4, 5);
        if(manager.documents.containsKey(4) && manager.documents.containsKey(5)) graph.addEdge(4, 5, 2);

        System.out.println("1. BFS from Doc ID 1\n2. DFS from Doc ID 1\n3. Detect Cycles\n4. Kruskal's MST");
        System.out.print("Choice: ");
        int c = Integer.parseInt(scanner.nextLine());
        switch(c) {
            case 1: graph.BFS(1); break;
            case 2: graph.DFS(1); break;
            case 3: System.out.println("Cycle exists: " + graph.isCyclic()); break;
            case 4: graph.kruskalMST(); break;
        }
    }

    private static void shortestPathMenu() {
        System.out.println("\n--- Shortest Path Algorithms ---");
        List<Document> allDocs = manager.getAllDocuments();
        if(allDocs.isEmpty()) { System.out.println("No documents."); return; }
        
        int V = 6; // Max nodes 0..5
        Graph graph = new Graph(V, manager.documents);
        graph.addEdge(1, 2, 10);
        graph.addEdge(2, 3, 15);
        graph.addEdge(3, 1, 20);
        graph.addEdge(1, 4, 5);
        graph.addEdge(4, 5, 2);
        
        ShortestPath sp = new ShortestPath();
        System.out.println("1. Dijkstra (from Doc 1)\n2. Bellman-Ford (from Doc 1)\n3. Floyd-Warshall All Pairs\n4. Topological Sorting (Workflow Dependencies)");
        System.out.print("Choice: ");
        int c = Integer.parseInt(scanner.nextLine());
        switch(c) {
            case 1: sp.dijkstra(graph.getAdjMatrix(), 1, V); break;
            case 2: sp.bellmanFord(graph, 1); break;
            case 3: sp.floydWarshall(graph.getAdjMatrix(), V); break;
            case 4:
                Graph dag = new Graph(V, manager.documents);
                // Creating a DAG for topological sort
                dag.addDirectedEdge(1, 2, 1);
                dag.addDirectedEdge(1, 3, 1);
                dag.addDirectedEdge(3, 4, 1);
                dag.addDirectedEdge(2, 5, 1);
                TopologicalSort ts = new TopologicalSort();
                ts.topologicalSort(dag);
                break;
        }
    }

    private static void analyticsMenu() {
        System.out.println("\n--- Analytics ---");
        List<Document> docs = manager.getAllDocuments();
        if (docs.isEmpty()) { System.out.println("No documents."); return; }
        
        // Find max ID for array sizing
        int maxId = 0;
        for (Document d : docs) if (d.getDocId() > maxId) maxId = d.getDocId();
        
        int[] accesses = new int[maxId + 1];
        for (Document d : docs) accesses[d.getDocId()] = d.getAccessCount();
        
        System.out.println("1. Segment Tree Range Sum Query (Total accesses between IDs)");
        System.out.println("2. Fenwick Tree Prefix Sum (Total accesses up to an ID)");
        System.out.print("Choice: ");
        int c = Integer.parseInt(scanner.nextLine());
        
        if (c == 1) {
            SegmentTree st = new SegmentTree(accesses);
            System.out.print("Start ID: "); int start = Integer.parseInt(scanner.nextLine());
            System.out.print("End ID: "); int end = Integer.parseInt(scanner.nextLine());
            System.out.println("Total Accesses in Range: " + st.query(start, end));
        } else if (c == 2) {
            FenwickTree ft = new FenwickTree(maxId);
            for (int i = 0; i <= maxId; i++) {
                if(accesses[i] > 0) ft.update(i, accesses[i]);
            }
            System.out.print("Prefix Sum up to ID: "); int end = Integer.parseInt(scanner.nextLine());
            System.out.println("Total Accesses up to ID " + end + ": " + ft.getPrefixSum(end));
        }
    }
}
