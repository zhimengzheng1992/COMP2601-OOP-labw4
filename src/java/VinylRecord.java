/**
 * VinylRecord class represents a vinyl record music media item.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-10-07
 */
public class VinylRecord extends MusicMedia{

    public static final int SIZE_12_INCHES = 12;
    public static final int SIZE_10_INCHES = 10;
    public static final int SIZE_7_INCHES  = 7;

    public static final int WEIGHT_140G    = 140;
    public static final int WEIGHT_180G    = 180;
    public static final int WEIGHT_200G    = 200;
    public static final int WEIGHT_100G    = 100;
    public static final int WEIGHT_40G     = 40;

    public static final int MIN_TRACKS     = 1;

    private int noTracks;
    private int size;
    private int weightG;

    /**
     * Static validation method required by the lab.
     * @throws IllegalArgumentException if any parameter is invalid
     * @param noTracks the number of tracks on the vinyl record
     * @param size the size of the vinyl record in inches (SIZE_7_INCHES, SIZE_10_INCHES, or SIZE_12_INCHES)
     * @param weightG the weight of the vinyl record in grams
     */
    private static void validate(final int noTracks,
                                 final int size,
                                 final int weightG) {
        if (noTracks < MIN_TRACKS) {
            throw new IllegalArgumentException("Number of tracks must be at least " + MIN_TRACKS + ".");
        }

        if (size != SIZE_7_INCHES && size != SIZE_10_INCHES && size != SIZE_12_INCHES) {
            throw new IllegalArgumentException("Invalid size. Must be 7, 10, or 12 inches.");
        }

        if (size == SIZE_12_INCHES && !(weightG == WEIGHT_140G || weightG == WEIGHT_180G || weightG == WEIGHT_200G)) {
            throw new IllegalArgumentException("Invalid weight for 12-inch vinyl. Must be 140g, 180g, or 200g.");
        }

        if (size == SIZE_10_INCHES && weightG != WEIGHT_100G) {
            throw new IllegalArgumentException("Invalid weight for 10-inch vinyl. Must be 100g.");
        }

        if (size == SIZE_7_INCHES && weightG != WEIGHT_40G) {
            throw new IllegalArgumentException("Invalid weight for 7-inch vinyl. Must be 40g.");
        }
    }

    /**
     * Constructor for VinylRecord.
     * @param songTitle the title of the song
     * @param artist the artist of the song
     * @param noTracks the number of tracks on the vinyl record
     * @param size the size of the vinyl record in inches (7, 10, or 12)
     * @param weightG the weight of the vinyl record in grams
     * @throws IllegalArgumentException if size is not 7, 10, or 12 inches
     *                                  or if weightG is not appropriate for the given size
     */
    public VinylRecord(final String songTitle,
                       final String artist,
                       final int noTracks,
                       final int size,
                       final int weightG){
        super(songTitle, artist);

        validate(noTracks, size, weightG);

        this.noTracks = noTracks;
        this.size     = size;
        this.weightG  = weightG;

    }

    /**
     * Plays the vinyl record.
     */
    @Override
    public void play(){
        System.out.println("The vinyl record is being played.");
    }

    /**
     * Getter for number of tracks.
     * @return the number of tracks on the vinyl record
     */
    public int getNoTracks() {
        return noTracks;
    }

    /**
     * Setter for number of tracks.
     * @param noTracks the number of tracks on the vinyl record
     * @throws IllegalArgumentException if noTracks is less than MIN_TRACKS
     */
    public void setNoTracks(final int noTracks) {
        if(noTracks < MIN_TRACKS){
            throw new IllegalArgumentException("Number of tracks must be positive");
        }
        this.noTracks = noTracks;
    }

    /**
     * Getter for size.
     * @return the size of the vinyl record in inches
     */
    public int getSize() {
        return size;
    }

    /**
     * Setter for size.
     * @param size the size of the vinyl record in inches (7, 10, or 12)
     * @throws IllegalArgumentException if size is not 7, 10, or 12 inches
     */
    public void setSize(final int size) {
        if(size != SIZE_7_INCHES && size != SIZE_10_INCHES && size != SIZE_12_INCHES){
            throw new IllegalArgumentException("bad size");
        }
        this.size = size;
    }

    /**
     * Getter for weight in grams.
     * @return the weight of the vinyl record in grams
     */
    public int getWeightG() {
        return weightG;
    }

    /**
     * Setter for weight in grams.
     * @throws IllegalArgumentException if weightG is not appropriate for the given size
     * @param weightG the weight of the vinyl record in grams
     */
    public void setWeightG(final int weightG) {

        validate(noTracks, size, weightG);

        this.weightG = weightG;
    }

    @Override
    public String toString() {
        return "VinylRecord{" +
                "noTracks=" + noTracks +
                ", size=" + size +
                ", weightG=" + weightG +
                ", songTitle='" + getSongTitle() + '\'' +
                ", artist='" + getArtist() + '\'' +
                "} " ;
    }


}
