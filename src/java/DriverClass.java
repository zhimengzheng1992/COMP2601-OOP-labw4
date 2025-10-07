/**
 * Driver class to test the MusicMedia classes.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-10-07
 */
public class DriverClass {

    public static void main(String[] args){

        final MusicMedia compactDisc;
        final MusicMedia vinylRecord;
        final MusicMedia audioFile;

        compactDisc = new CompactDisc("Fortnight", "Taylor Swift", 17);
        vinylRecord = new VinylRecord("Come Together", "The Beatles", 17, 10, 100);
        audioFile = new AudioFile("Bohemian Rhapsody", "Queen","bohemian_rhapsody.mp3", 9812450);

        // Store all media in an array to demonstrate polymorphism
        final MusicMedia[] mediaCollection = { compactDisc, vinylRecord, audioFile };


        System.out.println("=== MUSIC MEDIA COLLECTION ===");
        for (MusicMedia media : mediaCollection) {
            System.out.println(media.toString());
            media.play();
            System.out.println("-------------------------------");
        }

        System.out.println("All media items have been played successfully.");
    }

}
