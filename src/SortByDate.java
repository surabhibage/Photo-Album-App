import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * This is the class that implements the SortingStrategy, hence it implements the sort method. It sorts the Photos by Date
 * @author Surabhi Bage
 * @version 1.0
 */
public class SortByDate implements SortingStrategy{

    /**
     * This is the overriden method of the SortingStratgy interface which sorts the Photos in acsending order according to their date 
     * @return the list of sorted Photos
     * {@inheritDoc}
     */
    @Override
    public List<Photo> sort(List<Photo> list) {
        Collections.sort(list, new Comparator<Photo>() {
            public int compare(Photo p1, Photo p2){
                return p1.getDateAdded().compareTo(p2.getDateAdded());
            }
        });
        return list;
    }


}
