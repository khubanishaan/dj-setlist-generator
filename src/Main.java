void main() {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Song> songs = new ArrayList<>();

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

    for (int i = 0; i < setlist.size(); i++) {
        Song song = setlist.get(i);

        IO.println((i + 1) + ". " + song.getTitle()
                + " | " + song.getArtist()
                + " | " + song.getBpm() + " BPM"
                + " | " + song.getGenre());
    }

    IO.print("\nWould you like to save this setlist? (Y/N): ");
    String answer = scanner.nextLine().trim();

    if (answer.equalsIgnoreCase("Y")) {
        String filename;

        do {
            IO.print("Enter a filename (without .txt): ");
            filename = scanner.nextLine().trim();

            if (filename.isEmpty()) {
                IO.println("Filename cannot be empty. Please try again.");
            }
        } while (filename.isEmpty());

        saveSetlist(setlist, filename);
    }
}

void saveSetlist(ArrayList<Song> setlist, String filename) {
    try (FileWriter writer = new FileWriter(filename + ".txt")) {

        writer.write("===== DJ SETLIST =====\n\n");

        for (int i = 0; i < setlist.size(); i++) {
            Song song = setlist.get(i);

            writer.write((i + 1) + ". " + song.getTitle()
                    + " | " + song.getArtist()
                    + " | " + song.getBpm() + " BPM"
                    + " | " + song.getGenre() + "\n");
        }

        IO.println("Setlist saved successfully to " + filename + ".txt!");

    } catch (IOException e) {
        IO.println("Error saving setlist: " + e.getMessage());
    }
}