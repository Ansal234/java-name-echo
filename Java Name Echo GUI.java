//Author : ANSAL MUHAMMED
//DATE : 14 - 04 - 2023
//PROGRAM : JAVA ICE4
//DESCRIPTION : 
// This Java program creates a GUI with a text field and a button. When the user enters their name and clicks the button, their name is printed to the console.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NameEcho extends JFrame {
    private JTextField name_field;  // declare a private instance variable for the text field
    private JButton button;         // declare a private instance variable for the button

    public NameEcho() {
        // set the window properties
        setTitle("Name Echo");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // create components
        name_field = new JTextField(15);    // create a new text field with 20 columns
        button = new JButton("Echo");       // create a new button with the label "Echo"
        
        // add components to the panel
        JPanel panel = new JPanel();        // create a new panel
        panel.add(new JLabel("Enter your name: "));  // add a label to the panel
        panel.add(name_field);              // add the text field to the panel
        panel.add(button);                  // add the button to the panel
        
        // add the panel to the frame
        add(panel);
        
        // add listener to the button
        button.addActionListener(new EchoButtonListener());  // add an ActionListener to the button
        
        // display the window
        setVisible(true);
    }

    // listener class for the button
    private class EchoButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            // get the user's name from the text field and print it to console
            String name = name_field.getText();    // get the text from the text field
            System.out.println("Your beautiful name is :  " + name);  // print the name to the console
        }
    }

    public static void main(String[] args) {
        new NameEcho();   // create a new instance of NameEcho
    }
}
