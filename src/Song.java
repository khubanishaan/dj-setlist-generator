public class Song {
    private final String title;
    private final String artist;
    private final int bpm;
    private final String genre;

    public Song(String title, String artist, int bpm, String genre) {
        this.title = title;
        this.artist = artist;
        this.bpm = bpm;
        this.genre = genre;
    }
    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getBpm() {
        return bpm;
    }

    public String getGenre() {
        return genre;
    }
}