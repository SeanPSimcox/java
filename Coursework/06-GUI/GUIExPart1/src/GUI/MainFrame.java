package GUI;

import java.awt.Dimension;
import javax.swing.*;

/**
 *
 * @author Shashoom
 */
public class MainFrame extends JFrame
{
    private MainPanel mainPanel;
    public MainFrame()
    {
        this.setTitle("GUI Example Part 1");
        mainPanel = new MainPanel();
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(new Dimension(250, 200));//new Dimension not needed
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
}
