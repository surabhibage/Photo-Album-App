
/**
 * This class implements the AlbumIterator interface 
 */
public class AlbumIterator implements Iterator{
    private PhotoAlbumModel model;
    private int index;

    /**
     * Constructor the of AlbumIterator class 
     * @param model takes the model to get the data structure to iterate over 
     * @param index this index holds the current Photo
     */
    public AlbumIterator(PhotoAlbumModel model, int index){
        this.model = model;
        this.index = index;
    }
    
    /**
     * checks if there is a next element in the collection
     * @return true if there is a next element, and false if not
     */
    @Override
    public boolean hasNext() {
        return index < this.model.getPhotos().size();
    }

    /**
     * this changes the index of the iterator and adds one to the index
     * @return It gives the next photo
     */
    @Override
    public Photo next() {
        if(hasNext()){
            return this.model.getPhotos().get(index++); //this is because we need the next index, and not the current one 
        }
        return null;
    }

    /**
     * checks if there is a previous element in the collection
     * @return true if there is a previous element, and false if not
     */
    @Override
    public boolean hasPrevious() {
        return index > 0;
    }

    /**
     * this gives the photo at the current position 
     * @return the photo at the current index 
     */
    @Override
    public Photo current() {
        return this.model.getPhotos().get(index);
    }

    /**
     * this changes the index of the iterator and subtracts one from the index
     * @return it gives the previous photo
     */
    @Override
    public Photo previous() {
        if(hasPrevious()){
            return this.model.getPhotos().get(index--); 
        }
        return null;
    }



}
