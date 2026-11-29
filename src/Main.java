import java.util.ArrayList;
import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Song> songs = new ArrayList<>();

    IO.println("===== DJ SETLIST GENERATOR =====");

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