package library.model;

/**
 * Represents a book in the personal library.
 */
public class Book {
    private String title;
    private String author;
    private String genre;
    private int year;
    private String status; // "Read", "Reading", "Unread"

    public Book(String title, String author, String genre, int year, String status) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.year = year;
        this.status = status;
    }

    public String getTitle()       { return title; }
    public String getAuthor()      { return author; }
    public String getGenre()       { return genre; }
    public int    getYear()        { return year; }
    public String getStatus()      { return status; }

    public void setTitle(String title)   { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setGenre(String genre)   { this.genre = genre; }
    public void setYear(int year)        { this.year = year; }
    public void setStatus(String status) { this.status = status; }

    /** Returns a CSV-formatted string for file storage. */
    public String toCsv() {
        return String.join(",", title, author, genre, String.valueOf(year), status);
    }

    /** Parses a CSV line back into a Book object. */
    public static Book fromCsv(String csv) {
        String[] parts = csv.split(",", 5);
        if (parts.length != 5) throw new IllegalArgumentException("Invalid CSV: " + csv);
        return new Book(parts[0], parts[1], parts[2], Integer.parseInt(parts[3].trim()), parts[4]);
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + year + ")";
    }
}
