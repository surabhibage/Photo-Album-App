import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * This class has the data structure which holds all the logic and photos. It consists of the mutator methods called on by the controller. It also notifies the view of changes when necessary.
 * @author Surabhi Bage
 * @version 1.0
 */
public class PhotoAlbumModel{

    private ArrayList<Photo> photos = new ArrayList<>();
    private PhotoAlbumView view;

    /**
     * This is the constructor of the PhotoAlbumModel class which takes the instance of the view 
     * @param view this is the view which is notified once changes occur 
     */
    public PhotoAlbumModel(PhotoAlbumView view){
        this.view = view;
    }
    
    /**
     * This is an accessor method that returns the arraylist of Photos
     * @return instance variables of arraylist Photos is returned
     */
    public ArrayList<Photo> getPhotos(){
        return this.photos;
    }

    /**
     * This method adds a Photo to the album 
     */
    public void addPhoto(){
        JFrame frame = new JFrame();
        frame.setSize(1300,200);
        frame.setVisible(true);

        JPanel panel = new JPanel();
        frame.add(panel);

        panel.add(new JLabel("Name: "));
        JTextField nameTextField = new JTextField(30);
        panel.add(nameTextField);

        panel.add(new JLabel("FilePath: "));
        JTextField filePathText = new JTextField(40);
        panel.add(filePathText);

        panel.add(new JLabel("Date(m/dd/yyyy): "));
        JTextField dateTextField = new JTextField(10);
        panel.add(dateTextField);

        JButton submitButton = new JButton("Submit");
        panel.add(submitButton);
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e ){

                String name = nameTextField.getText();
                String filePath = filePathText.getText();
                String dateString = dateTextField.getText();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy");
                LocalDate date = LocalDate.parse(dateString, formatter);
                File file = new File(filePath);
                
                if(file.exists()){
                    Photo newPhoto = new Photo(name, filePath, date, file.length());
                    PhotoAlbumModel.this.photos.add(newPhoto);
                    JLabel confirmLabel = new JLabel("Photo has been added!");
                    panel.add(confirmLabel);
                }
                else{
                    JLabel confirmLabel = new JLabel("The given file does not exist.");
                    panel.add(confirmLabel);
                }

                SortingStrategy s2 = new SortByDate();
                sortByNameByDateBySize(s2);

                PhotoAlbumModel.this.view.notifyRepaint();
                panel.revalidate();
            }
        });  
        
    }
    
    /**
     * This method deletes a Photo in the album
     */
    public void deletePhoto(){

        JFrame deleteFrame = new JFrame();
        deleteFrame.setSize(900,200);
        deleteFrame.setVisible(true);

        JPanel panel = new JPanel();
        deleteFrame.add(panel);

        JLabel deleteLabel = new JLabel("Name of Photo to delete: ");
        JTextField name = new JTextField(30);

        panel.add(deleteLabel);
        panel.add(name);

        JButton submitButton = new JButton("Submit");
        panel.add(submitButton);
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                ArrayList<Photo> photosToDelete = new ArrayList<>();
                int photosToDeleteCount = 0;
                for(Photo photo : photos){
                    if(photo.getName().equals(name.getText())){
                        photosToDelete.add(photo);
                        photosToDeleteCount++;
                    }
                }
                if(photosToDeleteCount != 0){
                    PhotoAlbumModel.this.photos.removeAll(photosToDelete);
                    JLabel confirmLabel = new JLabel("Photo has been deleted!");
                    panel.add(confirmLabel);
                }
                else{
                    JLabel confirmLabel = new JLabel("This photo doesn't exist in the album.");
                    panel.add(confirmLabel);
                }

                PhotoAlbumModel.this.view.notifyRepaint();
                panel.revalidate();
            }
        });

    }

    /**
     * This method helps in iterating through the Photos in the album, and displays the current photo 
     * @param index is the index of the current Photo bring accessed using the next and previous buttons 
     */
    public void nextOrPreviousPhoto(int index){

        AlbumIterator iterator = new AlbumIterator(this, index);
        if(iterator.hasNext()){
            String filePath = this.photos.get(index).getFilePath();
            ImageIcon image = new ImageIcon(filePath);
            Image i = image.getImage().getScaledInstance(1000, 1000, Image.SCALE_SMOOTH);
            ImageIcon i1 = new ImageIcon(i);

            // int originalWidth = i1.getIconWidth();
            // int originalHeight = i1.getIconHeight();
        
            // // Calculate scale factor to preserve aspect ratio
            // double scale = Math.min((double) 800 / originalWidth, 
            //                         (double) 800 / originalHeight);
        
            // int newWidth = (int) (originalWidth * scale);
            // int newHeight = (int) (originalHeight * scale);
        
            // Image scaled = i1.getImage().getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);

            // ImageIcon scaledIcon = new ImageIcon(scaled);

            // JLabel label = new JLabel(scaledIcon);
            JLabel label = new JLabel(i1);
            this.view.getViews().get(1).displayCenterImage(label);
        }
    }

    /**
     * This method sorts the photos 
     * @param s is the SortingStrategy which tells the method how to sort the Photos, by name, by ,size, or by date
     */
    public void sortByNameByDateBySize(SortingStrategy s){
        s.sort(this.photos);
        this.view.notifyRepaint();
    }

}
