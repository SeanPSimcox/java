package quizmaster;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import quiz.MainFrame;

/**
 * Represents the Quiz Master application's main class.
 * This class initializes the quiz, manages questions, and user input.
 * It provides a 'main' method to start the application.
 * 
 * @author Shashoom
 */
public class QuizMaster 
{
    private static Quiz myQuiz = new Quiz ();
    
    /**
     * RQetrieves the initialized quiz.
     * 
     * @return the quiz instance
     */
    public static Quiz GetQuiz()
    {
        return myQuiz;
    }
    /**
     * The main method to start the Quiz Master application.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        readFile("quizQuestions.txt");
        
             /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
        
    }
    /**
     * Reads quiz questions from a file and initializes the quiz.
     * 
     * @param filename the name of the file containing the quiz questions 
     */
    private static void readFile(String filename) 
    {
        File inFile = new File(filename);
        try 
        {
            Scanner input = new Scanner(inFile);
            while(input.hasNextLine())
            {
                String[] choices = new String[4];
                String question = input.nextLine();
                choices[0] = input.nextLine();
                choices[1] = input.nextLine();
                choices[2] = input.nextLine();
                choices[3] = input.nextLine();
                String answer = input.nextLine();
                
                myQuiz.add(question, choices, answer);
                
            }
            System.out.println("read file " + filename);
        } 
        catch (FileNotFoundException ex) 
        {
            //Handle or not handle the exception 9e.g., print an error message.
        }
        
    }
    
    
}
