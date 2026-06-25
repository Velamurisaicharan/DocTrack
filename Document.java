import java.io.Serializable;
import java.util.Date;

public class Document implements Serializable, Comparable<Document> {
    private static final long serialVersionUID = 1L;

    private int docId;
    private String title;
    private String author;
    private String category;
    private Date uploadDate;
    private double fileSize; // in MB
    private int accessCount;

    public Document(int docId, String title, String author, String category, double fileSize) {
        this.docId = docId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.uploadDate = new Date(); // Current date
        this.fileSize = fileSize;
        this.accessCount = 0;
    }

    public int getDocId() { return docId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Date getUploadDate() { return uploadDate; }
    public double getFileSize() { return fileSize; }
    public int getAccessCount() { return accessCount; }
    
    public void incrementAccessCount() {
        this.accessCount++;
    }

    @Override
    public int compareTo(Document other) {
        return Integer.compare(this.docId, other.docId);
    }

    @Override
    public String toString() {
        return String.format("DocID: %d | Title: %s | Author: %s | Category: %s | Size: %.2f MB | Accesses: %d", 
                             docId, title, author, category, fileSize, accessCount);
    }
}
