/**
 * AudioFile class represents an audio file with attributes such as file name and file size.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-10-07
 */
public class AudioFile
        extends MusicMedia
        implements FileManager {

    public static final int MIN_FILE_SIZE_BPS = 1;

    private String fileName;
    private int fileSizeBPS;

    /**
     * Constructor for AudioFile.
     * @param songTitle the title of the song
     * @param artist the artist of the song
     * @param fileName the name of the file
     * @param fileSizeBPS the size of the file in bytes per second
     * @throws IllegalArgumentException if fileName is null or if fileSizeBPS is less than or equal to MIN_FILE_SIZE_BPS
     */
    public AudioFile(final String songTitle,
                     final String artist,
                     final String fileName,
                     final int fileSizeBPS) {

        super(songTitle, artist);

        if(fileName == null || fileName.isBlank()){
            throw new IllegalArgumentException("bad file name");
        }
        if(fileSizeBPS <= MIN_FILE_SIZE_BPS){
            throw new IllegalArgumentException("bad file size");
        }

        this.fileName = fileName;
        this.fileSizeBPS = fileSizeBPS;
    }

    /**
     * Additional constructor to demonstrate use of this().
     * @param songTitle the title of the song
     * @param artist the artist of the song
     * @param fileName the name of the file
     */
    public AudioFile(final String songTitle,
                     final String artist,
                     final String fileName) {
        this(songTitle, artist, fileName, 320); // Default to 320 bps
    }

    /**
     * Plays the audio file.
     */
    @Override
    public void play(){
        System.out.println("The file is being played");
    }

    /**
     * Getter for file name.
     * @return the name of the file
     */
    public String getFileName() {
        return fileName;
    }

    /**
     * Setter for file name.
     * @param fileName the name of the file
     * @throws IllegalArgumentException if fileName is null or blank
     */
    public void setFileName(final String fileName) {
        if(fileName == null || fileName.isBlank()){
            throw new IllegalArgumentException("bad file name");
        }
        this.fileName = fileName;
    }

    /**
     * Getter for file size in bytes per second.
     * @return the size of the file in bytes per second
     */
    public int getFileSizeBPS() {
        return fileSizeBPS;
    }

    /**
     * Setter for file size in bytes per second.
     * @param fileSizeBPS the size of the file in bytes per second
     * @throws IllegalArgumentException if fileSizeBPS is less than or equal to MIN_FILE_SIZE_BPS
     */
    public void setFileSizeBPS(int fileSizeBPS) {
        if(fileSizeBPS <= MIN_FILE_SIZE_BPS){
            throw new IllegalArgumentException("bad file size");
        }
        this.fileSizeBPS = fileSizeBPS;
    }

    /**
     * Saves the file.
     * @param fileName the name of the file to be saved
     */
    @Override
    public void save(String fileName) {
        System.out.println("The file has been saved.");
    }

    /**
     * Deletes the file.
     * @param fileName the name of the file to be deleted
     */
    @Override
    public void delete(String fileName) {
        System.out.println("The file has been deleted.");
    }

    /**
     * String representation of the AudioFile object.
     * @return string representation of the AudioFile object
     */
    @Override
    public String toString() {
        return "AudioFile{" +
                "fileName='" + fileName + '\'' +
                ", fileSizeBPS=" + fileSizeBPS +
                ", songTitle='" + getSongTitle() + '\'' +
                ", artist='" + getArtist() + '\'' +
                '}';
    }
}
