package in.sp.main.service;

import org.springframework.web.multipart.MultipartFile;

/**
 * Service interface for handling file uploads.
 */
public interface FileUploadService {

    /**
     * Saves an uploaded file to the uploads directory.
     * @param file the multipart file
     * @param subDirectory sub-folder inside uploads/ (e.g., "products", "gallery")
     * @return the relative path to the saved file
     */
    String saveFile(MultipartFile file, String subDirectory);

    /**
     * Deletes a file given its relative path.
     */
    void deleteFile(String filePath);
}
