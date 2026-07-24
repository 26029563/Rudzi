/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package randomguess.java;
import javax.swing.JOptionPane;
/**
 *
 * @author 26029563
 */
public class RandomGuessJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
              String name = "Think of a number between 1 and 10"; 
        JOptionPane.showMessageDialog(null, name);
        
        int number = (int)(Math.random()*10) + 1;
        JOptionPane.showMessageDialog(null,"The number is " + number);
        
        
              

        
    }
    
}
