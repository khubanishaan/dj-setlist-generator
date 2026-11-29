void main() {
    Song song1 = new Song("One More Time", "Daft Punk", 123, "House");

    IO.println("Song Title: " + song1.getTitle());
    IO.println("Artist: " + song1.getArtist());
    IO.println("BPM: " + song1.getBpm());
    IO.println("Genre: " + song1.getGenre());
}