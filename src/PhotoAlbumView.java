import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * This is the class which repaints panels when necessary and defines the look and feel of the program. 
 * @author Surabhi Bage
 * @version 1.0
 */
public class PhotoAlbumView extends JPanel{

    /**
     * This method has an empty body as it has been overriden. It is called based on the specific type of view object 
     * @param label this is the label which holds the Photo which needs to by displayed
     */
    public void displayCenterImage(JLabel label){   }

    /**
     * This method has an empty body as it has been overriden. It is called based on the specific type of view object 
     */
    public void notifyRepaintForThumbnails(){    }

    /**
         * This is the paintComponent method which is called everytime the screen needs to be repainted 
         */
        @Override
        public void paintComponent(Graphics g){
            Graphics2D g2d = (Graphics2D) g;
            super.paintComponent(g2d);
            //notifyRepaint();
            //revalidate();
            //repaint();
        } 

    /**
     * This is the main repainting method for all the views 
     */
    public void notifyRepaint(){
        for(PhotoAlbumView v : this.views){
            v.removeAll();
            v.notifyRepaintForThumbnails();
            this.model.nextOrPreviousPhoto(0); 
            v.revalidate();
            v.repaint();
        }
    }

    public PhotoAlbumModel model;
    private ArrayList<PhotoAlbumView> views = new ArrayList<>();
    
    /**
     * The is the constructor for the PhotoAlbumView class, it initializes an arraylist which holds the different kinds of views(i.e. the LeftPanel and the CenterPanel)
     * @param model this is the instance of the PhotoAlbumModel which calls on the repaint methods in the view 
     */
    public PhotoAlbumView(PhotoAlbumModel model){
        this.model = model;
        this.views = new ArrayList<>();
    }

    /**
     * This method sets the model in the view 
     * @param model this is the instance of the model which is needed to be set in the view 
     */
    public void setModel(PhotoAlbumModel model) {
        this.model = model;
    }

    /**
     * This method gives the arraylist of the different kinds of views 
     * @return arraylist with the different views is returned 
     */
    public ArrayList<PhotoAlbumView> getViews(){
        return this.views;
    }

    /**
     * This is the class that is a inner class as well as a child class of the PhotoAlbumView
     */
    public class LeftPanel extends PhotoAlbumView{

        /**
         * This is the constructor of the LeftPanel, it also adds 'this' instacne of the LeftPanel to the list of views
         * @param model
         */
        public LeftPanel(PhotoAlbumModel model) {
            super(model);
            PhotoAlbumView.this.views.add(this);
        }
        
        /**
         * This method acts as a helper method for the repaint method specific to the LeftPanel(the notifyRepaintForThumbnails). It helps to display the thumbnails in the side panel.
         */
        public void showThumbnails(){

            for(Photo photo : PhotoAlbumView.this.model.getPhotos()){
                String filePath = photo.getFilePath();
                ImageIcon image = new ImageIcon(filePath);
                Image i = image.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                ImageIcon i1 = new ImageIcon(i);
                JLabel label = new JLabel(i1);
                this.add(label);
                this.add(new JLabel(photo.getName()));
            }
        }

        /**
         * This is the helper method which helps in repainting the thumbnails in the side panel specifically. It is a helper method for the main repainting method called notifyRepaint
         * {@inheritDoc}
         */
        @Override
        public void notifyRepaintForThumbnails(){
            this.removeAll(); //this removes all the existing picutres 
            showThumbnails(); //this adds thumbnails again
            this.revalidate();
            this.repaint();
        }
    
        

    }

    /**
     * This is an inner class as well as a child class for PhotoAlbumView 
     */
    public class CenterPanel extends PhotoAlbumView{

        public CenterPanel(PhotoAlbumModel model) {
            super(model);
            PhotoAlbumView.this.views.add(this);
        }
        
        /**
         * Overriden method that helps in displaying the Photo in the center panel of the screen, this is also a helper method for notifyRepaint
         * @param label this is the label which holds the Photo which needs to by displayed
         * {@inheritDoc}
         */
        @Override
        public void displayCenterImage(JLabel label){
            this.removeAll();
            this.add(label, BorderLayout.CENTER);
            this.revalidate();
            this.repaint();
        }
    }

}
