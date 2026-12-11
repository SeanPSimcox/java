package inclassguipart2;

import MyExceptions.TitleDuplicate;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 *
 * @author Shashoom
 */
public class InClassGUIPart2 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        String outputFile;
        String inputFile;
        File inFile;
        Scanner input;
        ArrayList<String> titles = new ArrayList<String>();
        String temp;
        
        outputFile = JOptionPane.showInputDialog("Enter the output file name");
        
        JFileChooser chooser = new JFileChooser("src");//"." (in the current folder)
        int status = chooser.showOpenDialog(null);
        
        if(status != JFileChooser.APPROVE_OPTION)
        {
            JOptionPane.showMessageDialog(null, "You didn't select shit");
        }
        else
        {
            inFile = chooser.getSelectedFile();
            inputFile =  inFile.getAbsolutePath();
            System.out.println(inputFile);
            
            try
            {
                input = new Scanner(inFile);
                while(input.hasNext())//boolean t/f
                {
                    try
                    {
                        temp = input.nextLine();
                        if(titles.contains(temp))
                        {
                            throw new TitleDuplicate("The title" + temp +
                                    "is a duplicate");//add message
                        }
                        else
                        {
                            titles.add(temp);
                        }
                    }
                    catch(TitleDuplicate ex)
                    {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                }
                
                if(titles.size() > 0)
                {
                    try
                    {
                        FileWriter fw = new FileWriter(outputFile);//how to write 
                        BufferedWriter bw = new BufferedWriter(fw);
                        PrintWriter outFile = new PrintWriter(bw);
                        
                        for(String temp2 : titles)
                        {
                            outFile.println(temp2);
                        }
                        outFile.close();//closes print file
                    }
                    catch(IOException ex)
                    {
                        System.out.println(ex.getMessage());
                    }
                }
            }
            catch(FileNotFoundException ex)
            {
                
            }
            
        }
    }
    
}
