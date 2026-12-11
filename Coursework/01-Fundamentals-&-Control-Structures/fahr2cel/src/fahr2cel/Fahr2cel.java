/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fahr2cel;

import java.util.Scanner;

/**
 * Convert Fahrenheit to Celsius. Using several hard coded values.
 * Using 3 variables for the fah and 3 variable for the cel.
 * Output the converted Temps
 * @author Shash
 */
public class Fahr2cel 

{

    /**
     * Declare constant fah1 as a decimal = 32.0
     * Declare constant fah2 as a decimal = 96.0
     * Declare constant fah3 as a decimal = -20.0
     * Declare cel1 as a decimal
     * Declare cel2 as a decimal
     * Declare cel3 as a decimal
     * (fah1 – 32) * 5/9 = cel1
     * (fah2 – 32) * 5/9 = cel2
     * (fah3 – 32) * 5/9 = cel3
     * 
     * Display "The fahrenheit temperature ",fah1, " converted to cel is ",cel1, EOL
     * Display "The fahrenheit temperature ",fah2, " converted to cel is ",cel2, EOL
     * Display "The fahrenheit temperature ",fah3, " converted to cel is ",cel3, EOL
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        final double FAH1 = 32.0;
        final double FAH2 = 96.0;
        final double FAH3 = -20.0;
        double cel1;
        double cel2;
        double cel3;
        Scanner input = new Scanner(System.in);
        double FAH4, cel4;
        cel1 = (FAH1 - 32) * 5/9;
        cel2 = (FAH2 - 32) * 5/9;
        cel3 = (FAH3 - 32) * 5/9;
        
System.out.println("The fahrenheit temperature " + FAH1 + " converted to cel is " + cel1);
System.out.println("The fahrenheit temperature " + FAH2 + " converted to cel is " + cel2);
System.out.println("The fahrenheit temperature " + FAH3 + " converted to cel is " + cel3);

System.out.print("Enter a new farenheit temperature please: ");
        FAH4 = input.nextDouble();
        cel4 = (FAH4 - 32) * 5 / 9;
System.out.print("The fahrenheit temperature please " + FAH4 + " converted to cel is " + cel4);


    }
    
}
    

