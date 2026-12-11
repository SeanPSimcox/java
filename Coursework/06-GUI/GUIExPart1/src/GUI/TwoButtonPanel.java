/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;


/**
 *
 * @author Shashoom
 */
public class TwoButtonPanel extends JPanel
{
        protected JButton cmdCalc;
        protected JButton cmdClear;
        
        public TwoButtonPanel()
        {
            cmdCalc = new JButton("Calculate");
            cmdClear = new JButton("Clear");
            
            //this.setLayout(new GridLayout(1,2));
            this.add(cmdCalc);
            this.add(cmdClear);
        }
}
