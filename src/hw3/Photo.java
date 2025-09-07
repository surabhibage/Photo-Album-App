import java.time.LocalDate;

/**
 * This class stores the information for a particular Photo, like the seat name, filepath, dataeAdded and fileSize
 * @author Surabhi Bage
 * @version 1.0
 */
public class Photo {
   
    private String name;
    private String filePath;
    private LocalDate dateAdded;
    private long fileSize;

    /**
     * This is the constructor which aids in the creation of a new photo
     * @param name this is the name of the photo
     * @param filePath this is the filepath of the photo
     * @param dateAdded this is the date indicated by the user 
     * @param fileSize this is the file size of the Photo
     */
    public Photo(String name, String filePath, LocalDate dateAdded, long fileSize){
        this.name = name;
        this.filePath = filePath;
        this.dateAdded = dateAdded;
        this.fileSize = fileSize;
    }

    /**
     * This method gives us the name of the Photo
     * @return String name is returned
     */
    public String getName(){   return this.name;   }
    
    /**
     * This method gives us the File Path of the Photo
     * @return String file path is returned
     */
    public String getFilePath(){   return this.filePath;   }

    /**
     * This method gives us the Date of the Photo
     * @return LocalDate of the Photo is returned 
     */
    public LocalDate getDateAdded(){   return this.dateAdded;   }

    /**
     * This method gives us the File Size of the Photo
     * @return long file size is returned
     */
    public long getFileSize(){   return this.fileSize;   }

    /**
     * This method sets the name of the Photo
     * @param name takes the String name as a parameter 
     */
    public void setName(String name){  this.name = name;   }

    /**
     * This method sets the File Path of the Photo
     * @param filepath takes the String file path as a parameter 
     */
    public void setFilePath(String filePath){  this.filePath = filePath;   }

    /**
     * This method sets the date of the Photo
     * @param dateAdded takes the LocalDate as a parameter 
     */
    public void setDateAdded(LocalDate dateAdded){  this.dateAdded = dateAdded;   }

    /**
     * This method sets the file size of the Photo
     * @param fileSize takes the long file size as a parameter 
     */
    public void setFileSize(long fileSize){  this.fileSize = fileSize;   }

}