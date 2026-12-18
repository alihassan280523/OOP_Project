package Packages.Frames;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class UserLogIn extends JFrame{
    
    JLabel label=new JLabel("OOP Project!");
    JPanel panel=new JPanel();

    

    JFrame frame=new JFrame();

    public UserLogIn(){

        label.setBounds(100, 0, 100, 50);
        label.setForeground(Color.WHITE);
        panel.setLayout(null);

        panel.add(label);
        panel.setBackground(Color.BLACK);

        frame.add(panel);
        frame.setTitle("Java App");
        frame.setSize(300,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    
}
