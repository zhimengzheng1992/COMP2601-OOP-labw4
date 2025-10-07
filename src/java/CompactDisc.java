/**
 * Represents a compact disc.
 * Demonstrates use of static and instance initializer blocks.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-10-07
 */
public class CompactDisc extends MusicMedia{

    public static final int MIN_NUMBER_OF_TRACKS = 0;
    public static final String READING_METHOD = "laser";

    private int noTracks;

    // Static initializer block — runs once when the class is first loaded
    static {
        System.out.println("[Static Block] CompactDisc class loaded into memory.");
    }

    // Instance initializer block — runs every time an instance is created, before constructor
    {
        System.out.println("[Initializer Block] Creating a new CompactDisc instance...");
    }

    /**
     * Constructor for CompactDisc
     * @param songTitle the title of the song
     * @param artist the artist of the song
     * @param noTracks the number of tracks on the CD
     * @throws IllegalArgumentException if the number of tracks is less than or equal to MIN_NUMBER_OF_TRACKS
     */
    public CompactDisc(String songTitle, String artist, int noTracks){
        super(songTitle, artist);

        if (noTracks <= MIN_NUMBER_OF_TRACKS){
            throw new IllegalArgumentException("Bad number of tracks");
        }
        this.noTracks = noTracks;
    }

    /**
     * Plays the compact disc.
     */
    @Override
    public void play(){
        System.out.println("The CD is being played.");
    }

    /**
     * Get the number of tracks.
     * @return the number of tracks
     */
    public int getNoTracks() {
        return noTracks;
    }

    /**
     * Set the number of tracks.
     * @param noTracks the number of tracks to set
     */
    public void setNoTracks(final int noTracks) {
        this.noTracks = noTracks;
    }

    /**
     * Returns a string representation of the CompactDisc object.
     * @return a string representation of the CompactDisc object
     */
    @Override
    public String toString() {
        return "CompactDisc{" +
                "noTracks=" + noTracks +
                ", readingMethod='" + READING_METHOD + '\'' +
                ", songTitle='" + getSongTitle() + '\'' +
                ", artist='" + getArtist() + '\'' +
                "} ";
    }
}
