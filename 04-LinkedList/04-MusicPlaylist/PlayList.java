import java.util.Random;

/**
 * A music playlist built on a <em>doubly</em> linked list of {@link Song}s.
 *
 * <p>The playlist keeps a "current" pointer to the song now playing. Moving
 * it with {@link #next()} and {@link #previous()} takes O(1) time, because
 * every node knows both of its neighbours. When repeat mode is on (see
 * {@link #setRepeat(boolean)}), the list behaves like a circular list:
 * going past the last song wraps around to the first, and going back from
 * the first song wraps around to the last.</p>
 *
 * <p>Songs are found by title, ignoring case. When several songs share a
 * title, methods that take a title act on the first one.</p>
 *
 * <p>This class is not thread-safe.</p>
 *
 * @see Song
 */
public class Playlist {

    /**
     * One entry in the playlist, holding a song and links to both
     * neighbours. Nested and private because only {@code Playlist} needs to
     * know about nodes.
     */
    private static class SongNode {
        /** The song stored in this node. */
        Song song;

        /** The previous node, or {@code null} if this is the first song. */
        SongNode prev;

        /** The next node, or {@code null} if this is the last song. */
        SongNode next;

        /**
         * Creates an unlinked node holding the given song.
         *
         * @param song the song to store
         */
        SongNode(Song song) {
            this.song = song;
        }
    }

    /** The playlist's name, shown by {@link #print()}. */
    private final String name;

    /** The first node, or {@code null} if the playlist is empty. */
    private SongNode head;

    /** The last node, or {@code null} if the playlist is empty. */
    private SongNode tail;

    /** The node of the song now playing, or {@code null} if the playlist is empty. */
    private SongNode current;

    /** The number of songs in the playlist. */
    private int size;

    /** Whether {@link #next()} and {@link #previous()} wrap around at the ends. */
    private boolean repeat;

    /**
     * Creates an empty playlist with the given name. Repeat mode starts off.
     *
     * @param name the name of the playlist
     */
    public Playlist(String name) {
        this.name = name;
    }

    // ---- building the playlist -------------------------------------

    /**
     * Adds a song at the end of the playlist.
     *
     * <p>If the playlist was empty, the new song also becomes the current
     * song. Runs in O(1) time.</p>
     *
     * @param song the song to add; must not be {@code null}
     */
    public void addSong(Song song) {
        SongNode node = new SongNode(song);
        if (head == null) {
            head = tail = current = node;
        } else {
            node.prev = tail;
            tail.next = node;
            tail = node;
        }
        size++;
    }

    /**
     * Inserts a song right after the current song, so it plays next
     * (like a music app's "Play next" button).
     *
     * <p>If the playlist is empty, this behaves like {@link #addSong(Song)}.
     * The current song does not change. Runs in O(1) time.</p>
     *
     * @param song the song to insert; must not be {@code null}
     */
    public void playNext(Song song) {
        if (current == null) { addSong(song); return; }
        SongNode node = new SongNode(song);
        node.prev = current;
        node.next = current.next;
        if (current.next != null) current.next.prev = node; else tail = node;
        current.next = node;
        size++;
    }

    /**
     * Removes the first song whose title matches, ignoring case.
     *
     * <p>If the removed song was the current song, the current pointer moves
     * to the following song, or to the previous one if it was the last song.
     * If the playlist becomes empty, there is no current song. Runs in O(n)
     * time.</p>
     *
     * @param title the title of the song to remove
     * @return {@code true} if a song was removed, {@code false} if no song
     *         had that title
     */
    public boolean removeSong(String title) {
        for (SongNode n = head; n != null; n = n.next) {
            if (n.song.getTitle().equalsIgnoreCase(title)) {
                if (n == current) current = (n.next != null) ? n.next : n.prev;
                if (n.prev != null) n.prev.next = n.next; else head = n.next;
                if (n.next != null) n.next.prev = n.prev; else tail = n.prev;
                size--;
                return true;
            }
        }
        return false;
    }

    /**
     * Moves the first song whose title matches (ignoring case) one position
     * up, by swapping it with the song before it.
     *
     * <p>The swap exchanges the songs stored in the two nodes, not the nodes
     * themselves. If either of the two songs is the current song, the
     * current pointer follows it, so the same song keeps playing. Runs in
     * O(n) time.</p>
     *
     * @param title the title of the song to move
     * @return {@code true} if the song was moved, {@code false} if no song
     *         had that title or it was already first
     */
    public boolean moveUp(String title) {
        for (SongNode n = head; n != null; n = n.next) {
            if (n.song.getTitle().equalsIgnoreCase(title)) {
                if (n.prev == null) return false;     // already first
                Song temp = n.song;
                n.song = n.prev.song;
                n.prev.song = temp;
                if (current == n) current = n.prev; else if (current == n.prev) current = n;
                return true;
            }
        }
        return false;
    }

    // ---- playing ---------------------------------------------------

    /**
     * Returns the song now playing, without moving.
     *
     * @return the current song, or {@code null} if the playlist is empty
     */
    public Song nowPlaying() {
        return current == null ? null : current.song;
    }

    /**
     * Skips to the next song and returns it.
     *
     * <p>At the last song, this wraps around to the first song if repeat
     * mode is on. If repeat is off, it returns {@code null} and the current
     * song stays the last one. Runs in O(1) time.</p>
     *
     * @return the new current song, or {@code null} if the playlist is empty
     *         or the end was reached with repeat off
     */
    public Song next() {
        if (current == null) return null;
        if (current.next != null) current = current.next;
        else if (repeat) current = head;              // wrap around: circular behaviour
        else return null;                             // end of playlist
        return current.song;
    }

    /**
     * Goes back to the previous song and returns it.
     *
     * <p>At the first song, this wraps around to the last song if repeat
     * mode is on. If repeat is off, it returns {@code null} and the current
     * song stays the first one. Runs in O(1) time.</p>
     *
     * @return the new current song, or {@code null} if the playlist is empty
     *         or the start was reached with repeat off
     */
    public Song previous() {
        if (current == null) return null;
        if (current.prev != null) current = current.prev;
        else if (repeat) current = tail;
        else return null;
        return current.song;
    }

    /**
     * Turns repeat mode on or off. With repeat on, {@link #next()} and
     * {@link #previous()} wrap around at the ends, as in a circular list.
     *
     * @param repeat {@code true} to turn repeat on, {@code false} to turn it off
     */
    public void setRepeat(boolean repeat) { this.repeat = repeat; }

    /**
     * Shuffles the order of the songs using the Fisher-Yates algorithm, then
     * makes the first song the current one.
     *
     * <p>The songs are copied into a temporary array, shuffled there, and
     * written back into the existing nodes, so the links between nodes are
     * not changed. The same seed always gives the same order, which makes
     * results repeatable for testing. Playlists with fewer than two songs
     * are left unchanged, including the current song. Runs in O(n) time with
     * O(n) extra space.</p>
     *
     * @param seed the seed for the random number generator
     */
    public void shuffle(long seed) {
        if (size < 2) return;
        SongNode[] nodes = new SongNode[size];
        int i = 0;
        for (SongNode n = head; n != null; n = n.next) nodes[i++] = n;
        Song[] songs = new Song[size];
        for (i = 0; i < size; i++) songs[i] = nodes[i].song;

        Random rnd = new Random(seed);
        for (i = size - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1);
            Song t = songs[i]; songs[i] = songs[j]; songs[j] = t;
        }
        for (i = 0; i < size; i++) nodes[i].song = songs[i];
        current = head;
    }

    // ---- info ------------------------------------------------------

    /**
     * Returns the number of songs in the playlist.
     *
     * @return the size of the playlist
     */
    public int size() { return size; }

    /**
     * Returns the total length of all songs, formatted as minutes and
     * seconds, for example {@code "12 min 05 s"}.
     *
     * <p>Runs in O(n) time.</p>
     *
     * @return the total duration as text; {@code "0 min 00 s"} for an empty playlist
     */
    public String totalDuration() {
        int total = 0;
        for (SongNode n = head; n != null; n = n.next) total += n.song.getDurationSeconds();
        return String.format("%d min %02d s", total / 60, total % 60);
    }

    /**
     * Prints the playlist to standard output: a header line with the name,
     * song count and total duration, then one numbered line per song. The
     * current song is marked with {@code >>}.
     */
    public void print() {
        System.out.println("Playlist \"" + name + "\" (" + size + " songs, " + totalDuration() + ")");
        int i = 1;
        for (SongNode n = head; n != null; n = n.next, i++) {
            String marker = (n == current) ? " >> " : "    ";
            System.out.println(marker + i + ". " + n.song);
        }
    }
}