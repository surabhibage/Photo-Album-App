/**
 * This interface allows us to navigate through a collection 
 */
public interface Iterator {

    /**
     * checks if there is a next element in the collection
     * @return true if there is a next element, and false if not
     */
    boolean hasNext(); // to check if there is a next element

    /**
     * checks if there is a previous element in the collection
     * @return true if there is a previous element, and false if not
     */
    boolean hasPrevious(); // to check if there is a previous element 

    /**
     * this gives the photo at the current position 
     * @return the photo at the current index 
     */
    Photo current(); // to get the photo at the current position

    /**
     * this changes the index of the iterator and adds one to the index
     * @return It gives the next photo
     */
    Photo next(); // to advance the iterator to the next position

    /**
     * this changes the index of the iterator and subtracts one from the index
     * @return it gives the previous photo
     */
    Photo previous(); // to advance the iterator to the previous position

    
}
