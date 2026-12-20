package Packages.Frames;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.classfile.AccessFlags;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class NewWindow extends JFrame implements ActionListener{
    
    private JPanel panel;
    private JLabel label;
    private JButton button;

    public NewWindow(){
        panel=new JPanel();
        panel.setBackground(Color.lightGray);

        label=new JLabel("Hello");
        label.setSize(new Dimension(100,100));

        button=new JButton("Click Me");
        button.addActionListener(this);

        panel.add(label);
        panel.add(button);

        setTitle("My App");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        add(panel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        this.dispose();
        new UserLogIn();
    }
}
