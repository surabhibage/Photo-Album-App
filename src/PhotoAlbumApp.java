import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;

import javax.swing.*;
import javax.swing.border.Border;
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
        //viewCenter.setLayout(new GridBagLayout());

        // viewCenter.setLayout(new BoxLayout(viewCenter, BoxLayout.Y_AXIS));
        // viewCenter.add(Box.createVerticalStrut(100)); // 100px empty space

        PhotoAlbumController controller = new PhotoAlbumController(bottomPanel, model);

        viewLeft.setBackground(new Color(100, 127, 188));
        //viewCenter.setBackground(new Color(250, 255, 218));
        bottomPanel.setBackground(new Color(68, 68, 78));

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        mainPanel.add(viewLeft, BorderLayout.WEST);
        mainPanel.add(viewCenter, BorderLayout.CENTER);
        
        frame.add(mainPanel);
        frame.setVisible(true);

    }
}
