import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * This is the class that implements the SortingStrategy, hence it implements the sort method. It sorts the Photos by Size
 * @author Surabhi Bage
 * @version 1.0
 */
public class SortBySize implements SortingStrategy{

    /**
     * This is the overriden method of the SortingStratgy interface which sorts the Photos in acsending order according to their size 
     * @return the list of sorted Photos
     * {@inheritDoc}
     */
    @Override
    public List<Photo> sort(List<Photo> list) {
        Collections.sort(list, new Comparator<Photo>() {
            public int compare(Photo p1, Photo p2){
                //File f1 = new File(p1.getFilePath());
                //File f2 = new File(p2.getFilePath());
                if(p1.getFileSize() > p2.getFileSize()){
                    return 1;
                }
                else if(p1.getFileSize() < p2.getFileSize()){
                    return -1;
                }
                else{
                    return 0;
                }
            }
        });
        return list;
    }
}
