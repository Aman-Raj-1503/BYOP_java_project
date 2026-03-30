package library.util;

import library.model.Book;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manages the collection of books.
 * Demonstrates: ArrayList, Collections, File I/O, Exception Handling.
 */
public class BookManager {
    private ArrayList<Book> books;
    private final String dataFile;

    public BookManager(String dataFile) {
        this.books = new ArrayList<>();
        this.dataFile = dataFile;
        loadFromFile();
    }

    /** Adds a new book to the collection. */
    public void addBook(Book book) {
        books.add(book);
        saveToFile();
    }

    /** Removes a book by its index. */
    public void removeBook(int index) {
        if (index < 0 || index >= books.size())
            throw new IndexOutOfBoundsException("Invalid book index: " + index);
        books.remove(index);
        saveToFile();
    }

    /** Returns all books. */
    public ArrayList<Book> getAllBooks() {
        return books;
    }

    /** Returns books that match the search query (title or author). */
    public List<Book> search(String query) {
        String lower = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(lower)
                          || b.getAuthor().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    /** Sorts the internal list by title alphabetically. */
    public void sortByTitle() {
        Collections.sort(books, Comparator.comparing(Book::getTitle));
    }

    /** Sorts the internal list by author alphabetically. */
    public void sortByAuthor() {
        books.sort(Comparator.comparing(Book::getAuthor));
    }

    /** Updates an existing book at the given index. */
    public void updateBook(int index, Book updated) {
        if (index < 0 || index >= books.size())
            throw new IndexOutOfBoundsException("Invalid book index: " + index);
        books.set(index, updated);
        saveToFile();
    }

    /** Total number of books. */
    public int getCount() { return books.size(); }

    /** Count by read status. */
    public long countByStatus(String status) {
        return books.stream().filter(b -> b.getStatus().equalsIgnoreCase(status)).count();
    }

    // -------------------------------------------------------------------------
    // File I/O
    // -------------------------------------------------------------------------

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(dataFile))) {
            for (Book b : books) pw.println(b.toCsv());
        } catch (IOException e) {
            System.err.println("Error saving library: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File f = new File(dataFile);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    try {
                        books.add(Book.fromCsv(line));
                    } catch (Exception e) {
                        System.err.println("Skipping invalid entry: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading library: " + e.getMessage());
        }
    }
}
