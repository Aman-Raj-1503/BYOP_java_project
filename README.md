# 📚 Personal Library Manager

A simple Java desktop application to manage your personal book collection. Built with **Java Swing** for the GUI and an **ArrayList**-backed data model that persists to a CSV file.

---

## Features

- **Add / Edit / Delete** books (Title, Author, Genre, Year, Read Status)
- **Live search** — filter books instantly by title or author
- **Sort** by Title or Author with one click
- **Persistent storage** — your library is saved automatically to `library_data.csv`
- **Stats bar** — see how many books you've read, are reading, or haven't started

---

## Screenshots

> *Run the app to see it in action!*

---

## Requirements

| Tool | Version |
|------|---------|
| Java JDK | 17 or higher |

No external libraries or build tools required — the project uses only the Java standard library.

---

## How to Run

### Option 1 — Command Line (recommended)

```bash
# 1. Clone the repository
git clone https://github.com/<your-username>/LibraryManager.git
cd LibraryManager

# 2. Compile all source files
javac -d out -sourcepath src src/library/ui/LibraryApp.java

# 3. Run the application
java -cp out library.ui.LibraryApp
```

### Option 2 — IDE (IntelliJ IDEA / Eclipse / VS Code)

1. Open the project folder in your IDE.
2. Mark `src` as the **Sources Root**.
3. Run `library.ui.LibraryApp` as the main class.

---

## Project Structure

```
LibraryManager/
├── src/
│   └── library/
│       ├── model/
│       │   └── Book.java           # Data model
│       ├── util/
│       │   └── BookManager.java    # Business logic (ArrayList, File I/O)
│       └── ui/
│           ├── LibraryApp.java     # Main window (JFrame)
│           ├── BookTableModel.java # JTable data model
│           └── AddEditBookDialog.java # Add/Edit dialog
├── library_data.csv                # Auto-generated on first run
└── README.md
```

---

## Usage

| Action | How |
|--------|-----|
| Add a book | Click **➕ Add**, fill in the form, click Save |
| Edit a book | Select a row → click **✏️ Edit** |
| Delete a book | Select a row → click **🗑 Delete** |
| Search | Type in the search box (top right) |
| Sort | Click **Sort by Title** or **Sort by Author** |

The app saves your data automatically — no manual save needed.

---

## Data Storage

Books are stored in `library_data.csv` in the same directory you run the app from. Each line represents one book:

```
The Pragmatic Programmer,David Thomas,Technology,1999,Read
Clean Code,Robert C. Martin,Technology,2008,Unread
```

---

## Concepts Demonstrated

- **Object-Oriented Programming** — `Book` model, `BookManager` service, Swing UI classes
- **Collections & Arrays** — `ArrayList<Book>`, `Collections.sort()`, Stream API for filtering
- **File I/O** — `BufferedReader` / `PrintWriter` for CSV persistence
- **Exception Handling** — Input validation, file read/write error handling
- **GUI (Swing)** — `JFrame`, `JTable`, `JDialog`, `JComboBox`, layout managers

---

## License

MIT — free to use and modify.
