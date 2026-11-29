import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.StandardOpenOption;

void main() {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Song> songs = new ArrayList<>();

    // The collection starts empty each time the program runs.
    // Songs are shared between menu methods during the current session.
    boolean running = true;

    while (running) {
        IO.println("\n===== DJ SETLIST GENERATOR =====");
        IO.println("1. Add Song");
        IO.println("2. View Songs");
        IO.println("3. Generate Setlist");
        IO.println("4. Exit");

        IO.print("Enter your choice: ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                addSong(scanner, songs);
                break;

            case "2":
                viewSongs(songs);
                break;

            case "3":
                generateAndDisplaySetlist(songs, scanner);
                break;

            case "4":
                IO.println("Goodbye!");
                running = false;
                break;

            default:
                IO.println("Invalid choice. Please try again.");
        }
    }
}

void addSong(Scanner scanner, ArrayList<Song> songs) {
    String title;

    do {
        IO.print("Enter song title: ");
        title = scanner.nextLine().trim();

        if (title.isEmpty()) {
            IO.println("Song title cannot be empty. Please try again.");
        }
    } while (title.isEmpty());

    String artist;

    do {
        IO.print("Enter artist: ");
        artist = scanner.nextLine().trim();

        if (artist.isEmpty()) {
            IO.println("Artist cannot be empty. Please try again.");
        }
    } while (artist.isEmpty());

    int bpm = 0;

    // Keep asking until the BPM is a valid positive whole number.
    // Using try/catch prevents invalid text from crashing the program.
    while (bpm <= 0) {
        IO.print("Enter BPM: ");
        String input = scanner.nextLine().trim();

        try {
            bpm = Integer.parseInt(input);

            if (bpm <= 0) {
                IO.println("BPM must be greater than 0. Please try again.");
            }
        } catch (NumberFormatException e) {
            IO.println("Invalid BPM. Please enter a whole number.");
        }
    }

    String genre;

    do {
        IO.print("Enter genre: ");
        genre = scanner.nextLine().trim();

        if (genre.isEmpty()) {
            IO.println("Genre cannot be empty. Please try again.");
        }
    } while (genre.isEmpty());

    Song song = new Song(title, artist, bpm, genre);
    songs.add(song);

    IO.println("Song added successfully!");
    IO.println("Total songs: " + songs.size());
}

void viewSongs(ArrayList<Song> songs) {
    if (songs.isEmpty()) {
        IO.println("No songs added yet.");
        return;
    }

    IO.println("\n===== YOUR SONG COLLECTION =====");
    displaySongs(songs);
}

// Reuse the same formatting for the original collection
// and the generated setlist to avoid duplicated display logic.
void displaySongs(ArrayList<Song> songs) {
    for (int i = 0; i < songs.size(); i++) {
        Song song = songs.get(i);

        IO.println((i + 1) + ". " + song.getTitle()
                + " | " + song.getArtist()
                + " | " + song.getBpm() + " BPM"
                + " | " + song.getGenre());
    }
}


void generateAndDisplaySetlist(ArrayList<Song> songs, Scanner scanner) {
    if (songs.isEmpty()) {
        IO.println("No songs available. Please add songs first.");
        return;
    }

    ArrayList<Song> setlist = SetlistGenerator.generateSetlist(songs);

    IO.println("\n===== GENERATED DJ SETLIST =====");
    displaySongs(setlist);

    // Saving is optional so the user can preview the setlist first.
    String answer;

    do {
        IO.print("\nWould you like to save this setlist? (Y/N): ");
        answer = scanner.nextLine().trim();

        if (!answer.equalsIgnoreCase("Y")
                && !answer.equalsIgnoreCase("N")) {
            IO.println("Please enter Y or N.");
        }
    } while (!answer.equalsIgnoreCase("Y")
            && !answer.equalsIgnoreCase("N"));

    if (answer.equalsIgnoreCase("Y")) {

        // Allow users to choose between TXT and CSV export.
        String format;

        do {
            IO.println("\nChoose export format:");
            IO.println("1. TXT");
            IO.println("2. CSV");
            IO.print("Enter your choice: ");

            format = scanner.nextLine().trim();

            if (!format.equals("1") && !format.equals("2")) {
                IO.println("Invalid choice. Please enter 1 or 2.");
            }

        } while (!format.equals("1") && !format.equals("2"));

        String filename;

        // Restrict filenames to avoid invalid paths or directory traversal.
        do {
            IO.print("Enter a filename (without extension): ");
            filename = scanner.nextLine().trim();

            if (!filename.matches("[A-Za-z0-9][A-Za-z0-9 _-]*")) {
                IO.println("Invalid filename. Use letters, numbers, spaces, underscores, or hyphens.");
            }

        } while (!filename.matches("[A-Za-z0-9][A-Za-z0-9 _-]*"));

        // Save using the format selected by the user.
        if (format.equals("1")) {
            saveSetlist(setlist, filename);
        } else {
            saveSetlistCSV(setlist, filename);
        }
    }
}

// Save the generated setlist as a readable TXT file.
void saveSetlist(ArrayList<Song> setlist, String filename) {
    Path folder = Path.of("setlists");
    Path file = folder.resolve(filename + ".txt");

    try {
        // Store generated files separately from the Java source code.
        Files.createDirectories(folder);

        // CREATE_NEW prevents an existing setlist from being overwritten.
        try (BufferedWriter writer = Files.newBufferedWriter(
                file, StandardOpenOption.CREATE_NEW)) {

            writer.write("===== DJ SETLIST =====\n\n");

            for (int i = 0; i < setlist.size(); i++) {
                Song song = setlist.get(i);

                writer.write((i + 1) + ". " + song.getTitle()
                        + " | " + song.getArtist()
                        + " | " + song.getBpm() + " BPM"
                        + " | " + song.getGenre() + "\n");
            }
        }

        IO.println("Setlist saved successfully to " + file + "!");

    } catch (FileAlreadyExistsException e) {
        IO.println("A setlist with this filename already exists. Please choose another name.");
    } catch (IOException e) {
        IO.println("Error saving setlist: " + e.getMessage());
    }
}

// Save the generated setlist as CSV for use in spreadsheet applications.
void saveSetlistCSV(ArrayList<Song> setlist, String filename) {
    Path folder = Path.of("setlists");
    Path file = folder.resolve(filename + ".csv");

    try {
        // Keep CSV exports in the same folder as TXT exports.
        Files.createDirectories(folder);

        // CREATE_NEW prevents accidentally overwriting an existing CSV file.
        try (BufferedWriter writer = Files.newBufferedWriter(
                file, StandardOpenOption.CREATE_NEW)) {

            // Column names for spreadsheet applications.
            writer.write("Number,Title,Artist,BPM,Genre\n");

            for (int i = 0; i < setlist.size(); i++) {
                Song song = setlist.get(i);

                writer.write((i + 1) + ","
                        + escapeCSV(song.getTitle()) + ","
                        + escapeCSV(song.getArtist()) + ","
                        + song.getBpm() + ","
                        + escapeCSV(song.getGenre()) + "\n");
            }
        }

        IO.println("Setlist saved successfully to " + file + "!");

    } catch (FileAlreadyExistsException e) {
        IO.println("A setlist with this filename already exists. Please choose another name.");
    } catch (IOException e) {
        IO.println("Error saving CSV setlist: " + e.getMessage());
    }
}

// Double internal quotation marks and wrap text in quotes.
// This prevents commas and quotation marks in song names from
// creating extra CSV columns.
String escapeCSV(String value) {
    return "\"" + value.replace("\"", "\"\"") + "\"";
}

