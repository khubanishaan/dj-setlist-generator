import java.util.ArrayList;

public class SetlistGenerator {

    // A different genre is treated as an additional 10 BPM of transition cost.
    // This balances genre consistency with tempo similarity.
    private static final int GENRE_PENALTY = 10;

    /*
     * Transition Cost = |BPM1 - BPM2| + Genre Penalty
     *
     * Same genre: penalty = 0
     * Different genre: penalty = 10
     *
     * A lower cost indicates a more compatible transition according
     * to our simplified BPM and genre-based model.
     */
    public static int calculateTransitionCost(Song song1, Song song2) {
        int bpmDifference = Math.abs(song1.getBpm() - song2.getBpm());

        int genrePenalty = 0;

        if (!song1.getGenre().equalsIgnoreCase(song2.getGenre())) {
            genrePenalty = GENRE_PENALTY;
        }

        return bpmDifference + genrePenalty;
    }

    public static ArrayList<Song> generateSetlist(ArrayList<Song> songs) {

        // Work with a copy so the original song collection remains unchanged.
        ArrayList<Song> remaining = new ArrayList<>(songs);
        ArrayList<Song> setlist = new ArrayList<>();

        if (remaining.isEmpty()) {
            return setlist;
        }

        // Start with the lowest-BPM song to provide a consistent starting point.
        // If multiple songs have the same BPM, keep the first entered song.
        Song current = remaining.get(0);

        for (Song song : remaining) {
            if (song.getBpm() < current.getBpm()) {
                current = song;
            }
        }

        setlist.add(current);
        remaining.remove(current);

        // Greedy approach: repeatedly choose the remaining song with the
        // lowest immediate transition cost. This does not guarantee the
        // mathematically optimal order for the entire setlist.
        while (!remaining.isEmpty()) {
            Song bestNext = remaining.get(0);
            int lowestCost = calculateTransitionCost(current, bestNext);

            for (Song candidate : remaining) {
                int cost = calculateTransitionCost(current, candidate);

                if (cost < lowestCost) {
                    lowestCost = cost;
                    bestNext = candidate;
                }
            }

            setlist.add(bestNext);
            remaining.remove(bestNext);
            current = bestNext;
        }

        return setlist;
    }
}
