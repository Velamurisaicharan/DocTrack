import java.io.*;
import java.util.*;

public class SystemManager {
    private static final String DATA_FILE = "docutrack_data.dat";
    
    public Map<String, User> users;
    public Map<Integer, Document> documents;
    public User loggedInUser;

    public SystemManager() {
        users = new HashMap<>();
        documents = new HashMap<>();
        loadData();
        if (users.isEmpty()) {
            // Default admin
            users.put("admin", new User("admin", "admin123", "Admin"));
            users.put("user1", new User("user1", "pass123", "User"));
            // Generate sample data
            generateSampleData();
            saveData();
        }
    }

    private void generateSampleData() {
        System.out.println("Generating sample document data...");
        addDocument(new Document(1, "DSA Guide", "Alice", "Education", 2.5));
        addDocument(new Document(2, "Java Concurrency", "Bob", "Programming", 1.2));
        addDocument(new Document(3, "Algorithms Unlocked", "Charlie", "Education", 3.4));
        addDocument(new Document(4, "Data Science Basics", "Dave", "Data", 5.0));
        addDocument(new Document(5, "Graph Theory", "Eve", "Mathematics", 1.8));
    }

    public void addDocument(Document doc) {
        documents.put(doc.getDocId(), doc);
        saveData();
    }

    public void deleteDocument(int docId) {
        if (documents.containsKey(docId)) {
            documents.remove(docId);
            saveData();
            System.out.println("Document deleted.");
        } else {
            System.out.println("Document not found.");
        }
    }

    public void updateDocument(int docId, String title, String author, String category) {
        Document doc = documents.get(docId);
        if (doc != null) {
            doc.setTitle(title);
            doc.setAuthor(author);
            doc.setCategory(category);
            saveData();
            System.out.println("Document updated.");
        } else {
            System.out.println("Document not found.");
        }
    }

    public Document getDocument(int docId) {
        return documents.get(docId);
    }

    public List<Document> getAllDocuments() {
        return new ArrayList<>(documents.values());
    }

    public boolean login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            loggedInUser = user;
            return true;
        }
        return false;
    }

    public void logout() {
        loggedInUser = null;
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            users = (Map<String, User>) ois.readObject();
            documents = (Map<Integer, Document>) ois.readObject();
            System.out.println("Data loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("No previous data found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(users);
            oos.writeObject(documents);
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}
