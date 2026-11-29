/*
 * AlgorithmTest.java
 *
 * This file was created to test the DJ setlist generation algorithm,
 * including BPM differences, genre penalties, and song ordering.
 *
 * The tests ran successfully when this file was inside the src folder.
 * It was later moved to the tests folder to keep testing code
 * separate from the main application.
 */

import java.util.ArrayList;

void main() {
    ArrayList<Song> songs = new ArrayList<>();

    songs.add(new Song("Song A", "Artist A", 120, "House"));
    songs.add(new Song("Song B", "Artist B", 121, "EDM"));
    songs.add(new Song("Song C", "Artist C", 125, "House"));

    ArrayList<Song> setlist = SetlistGenerator.generateSetlist(songs);

    IO.println("===== GENERATED SETLIST =====");

    for (int i = 0; i < setlist.size(); i++) {
        Song song = setlist.get(i);

        IO.println((i + 1) + ". " + song.getTitle()
                + " | " + song.getBpm() + " BPM"
                + " | " + song.getGenre());
    }
}