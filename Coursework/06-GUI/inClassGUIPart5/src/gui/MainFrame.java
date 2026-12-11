package gui;

import java.awt.Color;
import static java.awt.Color.ORANGE;
import static java.awt.Color.PINK;
import static java.awt.Color.YELLOW;
import javax.swing.*;

/**
 *
 * @author Shashoom
 */
public class MainFrame extends javax.swing.JFrame
{
    protected JPanel jPanel1;
    protected JPanel jPanel2;
    
    public MainFrame()
    {
        initComponents();
        this.setTitle("In class 8");
    }
    
    private void initComponents() 
    {
        jPanel1 = new OutputPanel();
        jPanel2 = new OutputPanel();
        
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        lblOutput = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        rbRed = new javax.swing.JRadioButton();
        rbGreen = new javax.swing.JRadioButton();
        rbBlue = new javax.swing.JRadioButton();
        rbYellow = new javax.swing.JRadioButton();
        rbPink = new javax.swing.JRadioButton();
        rbOrange = new javax.swing.JRadioButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

    
            jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        rbRed.setBackground(new java.awt.Color(204, 0, 0));
        buttonGroup1.add(rbRed);
        rbRed.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        rbRed.setText("Red");
        rbRed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbRedActionPerformed(evt);
            }
        });

        rbGreen.setBackground(new java.awt.Color(0, 153, 0));
        buttonGroup1.add(rbGreen);
        rbGreen.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        rbGreen.setText("Green");
        rbGreen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbGreenActionPerformed(evt);
            }
        });

        rbBlue.setBackground(new java.awt.Color(0, 0, 153));
        buttonGroup1.add(rbBlue);
        rbBlue.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        rbBlue.setText("Blue");
        rbBlue.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbBlueActionPerformed(evt);
            }
        });

        rbYellow.setBackground(new java.awt.Color(255, 255, 0));
        buttonGroup2.add(rbYellow);
        rbYellow.setText("Yellow BK");
        rbYellow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbYellowActionPerformed(evt);
            }
        });

        rbPink.setBackground(new java.awt.Color(255, 51, 102));
        buttonGroup2.add(rbPink);
        rbPink.setText("Pink BK");
        rbPink.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbPinkActionPerformed(evt);
            }
        });

        rbOrange.setBackground(new java.awt.Color(204, 102, 0));
        buttonGroup2.add(rbOrange);
        rbOrange.setText("Orange BK");
        rbOrange.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbOrangeActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(rbBlue, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbGreen, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbRed, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rbYellow, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbPink, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbOrange, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(54, 54, 54))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbRed)
                    .addComponent(rbYellow))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbGreen)
                    .addComponent(rbPink))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbBlue)
                    .addComponent(rbOrange))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        
/*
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
*/
}
