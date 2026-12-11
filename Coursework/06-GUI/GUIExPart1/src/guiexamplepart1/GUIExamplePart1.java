package guiexamplepart1;

//import java.awt.*;
//import java.awt.event.*;
//import javax.swing.*;
import GUI.MainFrame;

/**
 *
 * @author Shashoom
 */
public class GUIExamplePart1 
{
    private static MainFrame mainFrame;
    /*
    private static JFrame mainFrame;
    private static JPanel mainPanel;
    private static JLabel lblMiles;
    private static JLabel lblGallons;
    private static JLabel lblMPG;
    private static JTextField txtMiles;
    private static JTextField txtGallons;
    private static JTextField txtMPG;
    private static JButton cmdCalc;
    private static JButton cmdClear;
    private static ButtonListener buttonListener;
    */

    /**
     * @param args the command line arguments
     */
     
    public static void main(String[] args) 
    {
        mainFrame = new MainFrame();
        /*
        mainFrame = new JFrame("GUI Example Part 1");
        mainPanel = new JPanel();
        lblMiles = new JLabel("Miles");
        lblGallons = new JLabel("Gallons");
        lblMPG = new JLabel("MPG");
        txtMiles = new JTextField(15);
        txtGallons = new JTextField(15);
        txtMPG = new JTextField(15);
        txtMPG.setEnabled(false);
        cmdCalc = new JButton("Calculate");
        cmdClear = new JButton("Clear");
 
        buttonListener = new ButtonListener();
        cmdCalc.addActionListener(buttonListener);
        cmdClear.addActionListener(buttonListener);
        
        mainPanel.add(lblMiles);
        mainPanel.add(txtMiles);
        mainPanel.add(lblGallons);
        mainPanel.add(txtGallons);
        mainPanel.add(lblMPG);
        mainPanel.add(txtMPG);
        mainPanel.add(cmdCalc);
        mainPanel.add(cmdClear);
        
        
        mainFrame.setContentPane(mainPanel);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(new Dimension(250, 200));//new Dimension not needed
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
        
     */   
    }
      /*  
    private static class ButtonListener implements ActionListener
    {

        @Override
        public void actionPerformed(ActionEvent event) 
        {
            if(event.getSource() == cmdClear)
            {
                txtMiles.setText("");
                txtGallons.setText("");
                txtMPG.setText("");
            }
            else
            {
                double mpg;
                
                mpg = Double.parseDouble(txtMiles.getText()) / 
                        Double.parseDouble(txtGallons.getText());
                
                txtMPG.setText(Double.toString(mpg));
            }
            
        }
            
    }
  }*/
}