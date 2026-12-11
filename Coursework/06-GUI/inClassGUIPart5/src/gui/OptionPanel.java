package gui;

import java.awt.Color;
import static java.awt.Color.ORANGE;
import static java.awt.Color.PINK;
import static java.awt.Color.YELLOW;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author Shashoom
 */
public class OptionPanel extends JPanel
{
    private ButtonGroup buttonGroup1;
    private ButtonGroup buttonGroup2;
    private javax.swing.JLabel lblOutput;
    private javax.swing.JRadioButton rbBlue;
    private javax.swing.JRadioButton rbGreen;
    private javax.swing.JRadioButton rbOrange;
    private javax.swing.JRadioButton rbPink;
    private javax.swing.JRadioButton rbRed;
    private javax.swing.JRadioButton rbYellow;
    private javax.swing.JPanel jPanel1;
    private MainFrame parent;
    
    public OptionPanel(JFrame parent)
    {
        this.parent = (MainFrame)parent;
        
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        lblOutput = new javax.swing.JLabel();
        rbRed = new javax.swing.JRadioButton();
        rbGreen = new javax.swing.JRadioButton();
        rbBlue = new javax.swing.JRadioButton();
        rbYellow = new javax.swing.JRadioButton();
        rbPink = new javax.swing.JRadioButton();
        rbOrange = new javax.swing.JRadioButton();
    }
    private void rbRedActionPerformed(java.awt.event.ActionEvent evt) {                                      
        lblOutput.setForeground(Color.RED);
    }                                     

    private void rbGreenActionPerformed(java.awt.event.ActionEvent evt) {                                        
        lblOutput.setForeground(Color.GREEN);
    }                                       

    private void rbBlueActionPerformed(java.awt.event.ActionEvent evt) {                                       
        lblOutput.setForeground(Color.BLUE);
    }                                      

    private void rbYellowActionPerformed(java.awt.event.ActionEvent evt) {                                         
        jPanel1.setBackground(YELLOW);
    }                                        

    private void rbPinkActionPerformed(java.awt.event.ActionEvent evt) {                                       
        jPanel1.setBackground(PINK);
    }                                      

    private void rbOrangeActionPerformed(java.awt.event.ActionEvent evt) {                                         
        jPanel1.setBackground(ORANGE);
    }
}
