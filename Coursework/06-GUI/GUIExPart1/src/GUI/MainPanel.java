package GUI;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author Shashoom
 */
public class MainPanel extends JPanel
{
        private JLabel lblMiles;
        private JLabel lblGallons;
        private JLabel lblMPG;
        private JTextField txtMiles;
        private JTextField txtGallons;
        private JTextField txtMPG;
        private TwoButtonPanel twoButtonPanel;
        private ButtonListener buttonListener;
        
        private JPanel fieldPanel;
        
    public MainPanel()
    {
        lblMiles = new JLabel("Miles");
        lblGallons = new JLabel("Gallons");
        lblMPG = new JLabel("MPG");
        txtMiles = new JTextField(15);
        txtGallons = new JTextField(15);
        txtMPG = new JTextField(15);
        txtMPG.setEnabled(false);
        twoButtonPanel = new TwoButtonPanel();
        
        fieldPanel = new JPanel();
        fieldPanel.setLayout(new GridLayout(3,2));

        buttonListener = new ButtonListener();
        twoButtonPanel.cmdCalc.addActionListener(buttonListener);
        twoButtonPanel.cmdClear.addActionListener(buttonListener);
        
        this.setLayout(new GridLayout(2,1));
        fieldPanel.add(lblMiles);
        fieldPanel.add(txtMiles);
        fieldPanel.add(lblGallons);
        fieldPanel.add(txtGallons);
        fieldPanel.add(lblMPG);
        fieldPanel.add(txtMPG);
        this.add(fieldPanel);
        this.add(twoButtonPanel);
        
    }
        private class ButtonListener implements ActionListener
    {

        @Override
        public void actionPerformed(ActionEvent event) 
        {
            if(event.getSource() == twoButtonPanel.cmdClear)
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
}
