/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lu1ex3;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Lu1ex3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
      {
      //3.1
         String word = JOptionPane.showInputDialog ("Enter a word - 'stop' to stop");
      //3.2  
         System.out.println ("The first letter is: " + word.charAt(0));
         System.out.println ("The last letter is: " + word.charAt(word.length()-1));
         System.out.println ();
      //3.3
         String temp = "";
         for (int w = word.length()-1 ; w >= 0; w--)
         {
            temp = temp + word.charAt (w);   
         }
         System.out.println ("The reversed word is: " + temp);
         System.out.println ();
       //3/4
         for (int i = 0 ; i <= word.length () / 2-1 ; i++)
         {
         	
            System.out.println(word.charAt(i));
            System.out.println(word.charAt(word.length() -1 - i));
         }
         if (word.length()%2 !=0)
            System.out.println(word.charAt(word.length()/2+1));
         System.out.println ();
      //3.5
         if (word.length()%2 !=0)
            System.out.println(word.charAt(word.length()/2));
         else 
            System.out.println(word.charAt(word.length()/2)+ " " + " " + word.charAt(word.length()/2+1));
         System.out.println ();
      //3.6
         word = word.toUpperCase();
         for (int i = 0 ; i < word.length(); i++)
         {
            if (word.charAt(i) == 'A' || word.charAt(i) == 'E' || word.charAt(i) == 'I' || word.charAt(i) == 'O' || word.charAt(i) == 'U')
               System.out.print (word.charAt(i) + " ");
         }
         System.out.println ();
      //3.7
         int count = 0;
         for (int i = 0 ; i < word.length()-1; i++)
         {
            if (word.charAt(i) == ' ')
               count++;
         }
         System.out.println ("The number of spaces " + count);
      }
    }
}

