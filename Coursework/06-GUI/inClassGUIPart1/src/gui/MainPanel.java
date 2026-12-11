package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.JLabel;

/**
 *
 * @author Shashoom
 */
public class MainPanel extends JPanel
{
    private TwoButtonPanel twoButtonPanel;
    private JLabel lblOutput;
    private ButtonListener buttonListener;
    
    public MainPanel()
    {
        twoButtonPanel = new TwoButtonPanel("Increment","Decrement");
        lblOutput = new JLabel("50");
        
        //twoButtonPanel.cmdOne.setText("Increment");
        //twoButtonPanel.cmdTwo.setText("Decrement");
        buttonListener = new ButtonListener();
        twoButtonPanel.cmdOne.addActionListener(buttonListener);
        twoButtonPanel.cmdTwo.addActionListener(buttonListener);
        
        this.add(lblOutput);
        this.add(twoButtonPanel);
    }
    
    private class ButtonListener implements ActionListener
    {

        @Override
        public void actionPerformed(ActionEvent e) 
        {
            String temp;
            int value;
            
            temp = lblOutput.getText();
            value = Integer.parseInt(temp);
            
            if(e.getSource() == twoButtonPanel.cmdOne)
            {
                value++;
            }
            else
            {
                value--;
            }
            lblOutput.setText(Integer.toString(value));
        }   
        
    }
}
