/**
 * Abstract class representing a music media item.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-10-07
 */
public abstract class MusicMedia {
    private String songTitle;
    private String artist;

    /**
     * Constructor for MusicMedia
     * @param songTitle the title of the song
     * @param artist the artist of the song
     * @throws IllegalArgumentException if songTitle or artist is null or blank
     */
    public MusicMedia(final String songTitle,
                      final String artist){

        if(songTitle == null || songTitle.isBlank()){
            throw new IllegalArgumentException("Song title cannot be null or blank");
        }
        if(artist == null || artist.isBlank()){
            throw new IllegalArgumentException("Artist cannot be null or blank");
        }
        this.songTitle = songTitle;
        this.artist = artist;
    }


    /**
     * Abstract method to play the music media.
     */
    public abstract void play();

    /**
     * Getter for song title.
     * @return the title of the song
     */
    public String getSongTitle() {
        return songTitle;
    }

    /**
     * Setter for song title.
     * @param songTitle the title of the song
     * @throws IllegalArgumentException if songTitle is null or blank
     */
    public void setSongTitle(final String songTitle) {
        if(songTitle == null || songTitle.isBlank()){
            throw new IllegalArgumentException("Song title cannot be null or blank");
        }
        this.songTitle = songTitle;
    }

    public String getArtist() {
        return artist;
    }

    /**
     * Setter for artist.
     * @param artist the artist of the song
     * @throws IllegalArgumentException if artist is null or blank
     */
    public void setArtist(final String artist) {
        if (artist == null || artist.isBlank()) {
            throw new IllegalArgumentException("Artist cannot be null or blank");
        }
        this.artist = artist;
    }

    /**
     * String representation of the MusicMedia object.
     * @return string representation of the MusicMedia object
     */
    @Override
    public String toString() {
        return "MusicMedia{" +
                "songTitle='" + songTitle + '\'' +
                ", artist='" + artist + '\'' +
                '}';
    }
}
