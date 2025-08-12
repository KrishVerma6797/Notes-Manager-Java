# Notes Manager 

A simple **command-line notes manager** built in Java that supports adding, viewing, and deleting notes.  
Notes are stored in a text file (`notes.txt`) for persistence.

## Features
- 📌 **Add Notes** — Write and save your notes permanently in a file.
- 📖 **View Notes** — See all saved notes with numbering.
- 🗑 **Delete All Notes** — Clear all stored notes instantly.
- 🚫 **Prevents Empty Notes** — Skips saving blank inputs.
- ⚡ **Menu-Driven Interface** — Easy navigation via numbered menu.

## How It Works
- Notes are stored in `notes.txt` in the same directory as the program.
- **FileWriter (append mode)** is used to add new notes without deleting old ones.
- **BufferedReader** is used for efficient reading.
- Input is handled safely to prevent scanner issues (`nextInt()` vs `nextLine()` problem avoided).

## Requirements
- Java 8 or higher
- A terminal/command prompt

## How to Run
1. Compile the program:
   ```bash
   javac main.java
   ```
2. Run the program:
```
java main
```
3. Follow the menu prompts to add, view, or delete notes.

## Example
```
--- Notes Manager ---
1. Add Note
2. View Notes
3. Delete All Notes
4. Exit
Choose an option: 1
Enter your note: Buy milk
NOTE SAVED!

--- Notes Manager ---
Choose an option: 2
--- YOUR NOTES ---
1. Buy milk
```
## Author
KRISH VERMA