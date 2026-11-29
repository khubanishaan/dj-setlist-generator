import java.util.ArrayList;

public class SetlistGenerator {

    /*
     * Transition Cost = |BPM1 - BPM2| + Genre Penalty
     *
     * Genre Penalty:
     * Same genre = 0
     * Different genre = 10
     *
     * A lower transition cost means a better recommended transition.
     * We use a penalty of 10 to balance BPM similarity with
     * genre consistency, without completely prioritizing either one.
     */

    public static int calculateTransitionCost(Song song1, Song song2) {
        int bpmDifference = Math.abs(song1.getBpm() - song2.getBpm());

        int genrePenalty = 0;

        if (!song1.getGenre().equalsIgnoreCase(song2.getGenre())) {
            genrePenalty = 10;
        }

        return bpmDifference + genrePenalty;
    }

    public static ArrayList<Song> generateSetlist(ArrayList<Song> songs) {
        ArrayList<Song> remaining = new ArrayList<>(songs);
        ArrayList<Song> setlist = new ArrayList<>();

        if (remaining.isEmpty()) {
            return setlist;
        }

        Song current = remaining.get(0);

        for (Song song : remaining) {
            if (song.getBpm() < current.getBpm()) {
                current = song;
            }
        }

        setlist.add(current);
        remaining.remove(current);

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