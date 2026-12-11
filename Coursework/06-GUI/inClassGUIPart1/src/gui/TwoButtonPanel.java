/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;


/**
 *
 * @author Shashoom
 */
public class TwoButtonPanel extends JPanel
{
        protected JButton cmdOne;
        protected JButton cmdTwo;
        
        public TwoButtonPanel(String cmd1, String cmd2)
        {
            cmdOne = new JButton(cmd1);
            cmdTwo = new JButton(cmd2);
            
            //this.setLayout(new GridLayout(1,2));
            this.add(cmdOne);
            this.add(cmdTwo);
        }
}
