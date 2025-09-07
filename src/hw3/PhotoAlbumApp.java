import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.*;
import javax.swing.border.MatteBorder;

/**
 * This class is has the main method which is the starting point of the program
 * @author Surabhi Bage
 * @version 1.0
 */
public class PhotoAlbumApp {

    /**
     * This is the main method, which is also the starting point for the program
     * @param args
     */
    public static void main(String[] args){

        JFrame frame = new JFrame("Photo Album Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        frame.setVisible(true);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());  

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBorder(new MatteBorder(1, 0, 0, 0, Color.blue));

        PhotoAlbumView mainView = new PhotoAlbumView(null);

        PhotoAlbumModel model = new PhotoAlbumModel(mainView);

        mainView.setModel(model);

        PhotoAlbumView.LeftPanel viewLeft = mainView.new LeftPanel(model);
        viewLeft.setPreferredSize(new Dimension(300,0));
        viewLeft.setBorder(new MatteBorder(2, 0, 0, 1, Color.BLUE));

        PhotoAlbumView.CenterPanel viewCenter = mainView.new CenterPanel(model);
        viewCenter.setBorder(new MatteBorder(2, 0, 0, 0, Color.BLUE));

        PhotoAlbumController controller = new PhotoAlbumController(bottomPanel, model);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        mainPanel.add(viewLeft, BorderLayout.WEST);
        mainPanel.add(viewCenter, BorderLayout.CENTER);
        
        frame.add(mainPanel);
        frame.setVisible(true);

    }
}
