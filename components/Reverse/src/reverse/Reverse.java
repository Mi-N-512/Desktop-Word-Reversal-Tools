/*Contributor 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package reverse;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Reverse {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        String wrd, temp = "";
        int count;
        wrd = JOptionPane.showInputDialog("Type in any word and enter");
        count = wrd.length(); // count is initialised
        for (int w = 0; w < wrd.length(); w++) {
            count = count -1;
            temp = temp + wrd.charAt(count);
        }
        System.out.println(temp);
        
        
        
        
        
    }
    
}
