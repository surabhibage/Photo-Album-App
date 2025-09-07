import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * This is the class that implements the SortingStrategy, hence it implements the sort method. It sorts the Photos by Name
 * @author Surabhi Bage
 * @version 1.0
 */
public class SortByName implements SortingStrategy{

    /**
     * This is the overriden method of the SortingStratgy interface which sorts the Photos in alphabetical order according to their Name 
     * @return the list of sorted Photos
     * {@inheritDoc}
     */
    @Override
    public List<Photo> sort(List<Photo> list) {
        Collections.sort(list, new Comparator<Photo>() {
            public int compare(Photo p1, Photo p2){
                return p1.getName().compareTo(p2.getName());
            }
        });
        return list;
    }

}
