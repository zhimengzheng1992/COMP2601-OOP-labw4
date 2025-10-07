/**
 * FileManager interface defines basic file operations
 * that can be implemented by any class dealing with file management.
 * @author Zhimeng Zheng - A01448516
 * @version 2025-10-07
 */
public interface FileManager {
    /**
     * Saves a file with the given file name.
     * @param fileName the name of the file to save
     */
    void save(final String fileName);

    /**
     * Deletes a file with the given file name.
     * @param fileName the name of the file to delete
     */
    void delete(final String fileName);
}
