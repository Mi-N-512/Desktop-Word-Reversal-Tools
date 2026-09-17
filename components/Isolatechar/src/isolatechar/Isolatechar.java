/*Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package isolatechar;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Isolatechar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        String  word = JOptionPane.showInputDialog("Enter a word.");
        System.out.println("The first letter is " + word.charAt(0));
        System.out.println("the last letter is " + word.charAt(word.length()-1));
        
        String temp = "";
        for (int w = word.length()-1; w>= 0; w-- ) {
            temp = temp + word.charAt(w);
        }
        System.out.println ("the reversed word is " + temp );
     
        
        
    }
    
}
