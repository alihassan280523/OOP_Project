package Packages.Frames;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.*;


public class UserLogIn extends JFrame implements  ActionListener{

    private JPanel panel;
    private JLabel usernameLabel;
    private JTextField usernameTextField;
    private JLabel passwordLabel;
    private JPasswordField passwordField;
    private JButton logInButton; 


    public UserLogIn(){

        usernameLabel=new JLabel("Username");
        usernameLabel.setFont(new Font("Times New Roman",Font.BOLD,25));
        usernameLabel.setBounds(100, 150, 120, 20);

        usernameTextField=new JTextField(20);
        usernameTextField.setBounds(100,175, 300, 40);
        usernameTextField.setFont(new Font("Times New Roman",Font.PLAIN,20));
        usernameTextField.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.white, Color.black));

        passwordLabel =new JLabel("Password");
        passwordLabel.setFont(new Font("Times New Roman",Font.BOLD,25));
        passwordLabel.setBounds(100,250,120,20);

        passwordField=new JPasswordField();
        passwordField.setBounds(100,275, 300, 40);
        passwordField.setFont(new Font("Times New Roman",Font.PLAIN,18));
        passwordField.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.white, Color.black));

        logInButton=new JButton("Sign in");
        logInButton.setFont(new Font("Times New Roman",Font.PLAIN,20));
        logInButton.setBounds(200,350,100,50);
        logInButton.setFocusable(false);
        logInButton.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.white, Color.black));
        logInButton.addActionListener(this);

        panel=new JPanel(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(270, 130, 500, 500);
        panel.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED,Color.WHITE, Color.lightGray));

        panel.add(usernameLabel);
        panel.add(usernameTextField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(logInButton);

        setSize(1024,1194);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(Color.darkGray);
        setLayout(null);
        add(panel);
        setVisible(true);
        
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==logInButton){

            this.dispose();
            new NewWindow();
        }

        
    }

}