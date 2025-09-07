import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * This class deals with the display of the buttons, hence it also acts as a communicator between the user and the program
 * @author Surabhi Bage
 * @version 1.0
 */
public class PhotoAlbumController {
    private JPanel panel;
    PhotoAlbumModel model;
    private int index;

    /**
     * This is the constructor for the PhotoAlbumController class. It also aids in displaying the buttons once the program is run. It also has an index which aids in the iteration process.
     * @param panel this is the bottom panel of the main screen, which holds all the buttons
     * @param model this is the model which holds the data structure. This model is what most the the mutator methods are called on once the button is clicked 
     */
    public PhotoAlbumController(JPanel panel, PhotoAlbumModel model){
        this.panel = panel;
        this.model = model;
        this.index = -1;
        displayButtons();
    }

    /**
     * This method helps to display all the buttons once the program is run 
     */
    private void  displayButtons(){
        JButton addButton = new JButton("Add Photo");
        this.panel.add(addButton);
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                model.addPhoto();
            }
        });

        JButton deleteButton = new JButton("Delete Photo");
        this.panel.add(deleteButton);
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                model.deletePhoto();
            }
        });
        
        JButton nextButton = new JButton("Next");
        this.panel.add(nextButton);

        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if(index < PhotoAlbumController.this.model.getPhotos().size()){
                    PhotoAlbumController.this.index++;
                }
                model.nextOrPreviousPhoto(index);
            }
        });

        JButton previousButton = new JButton("Previous");
        this.panel.add(previousButton);

        previousButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if(index > 0){
                    PhotoAlbumController.this.index--;
                }
                model.nextOrPreviousPhoto(index);
            }
        });

        JButton sortByNameButton = new JButton("Sort By Name");
        this.panel.add(sortByNameButton);

        sortByNameButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                SortingStrategy s1 = new SortByName();
                model.sortByNameByDateBySize(s1);
            }
        });

        JButton sortByDate = new JButton("Sort By Date");
        this.panel.add(sortByDate);

        sortByDate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                SortingStrategy s2 = new SortByDate();
                model.sortByNameByDateBySize(s2);
            }
        });

        JButton sortBySize = new JButton("Sort By Size");
        this.panel.add(sortBySize);

        sortBySize.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                SortingStrategy s3 = new SortBySize();
                model.sortByNameByDateBySize(s3);
            }
        });

    }

    

}
