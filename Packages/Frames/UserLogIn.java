package Packages.Frames;

import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.*;
import javax.swing.border.*;


public class UserLogIn extends JFrame implements  ActionListener,MouseListener{

    private JPanel panel;
    private JLabel usernameLabel;
    private JTextField usernameTextField;
    private JLabel passwordLabel;
    private JPasswordField passwordField;
    private JButton logInButton;
    private JButton signUpButton;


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
        logInButton.setBounds(160,350,80,50);
        logInButton.setFocusable(false);
        logInButton.setForeground(Color.gray);
        logInButton.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.white, Color.black));
        logInButton.addActionListener(this);
        logInButton.addMouseListener(this);

        signUpButton=new JButton("Sign up");
        signUpButton.setFont(new Font("Times New Roman",Font.PLAIN,20));
        signUpButton.setBounds(260,350,80,50);
        signUpButton.setFocusable(false);
        signUpButton.setForeground(Color.gray);
        signUpButton.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.white, Color.black));
        signUpButton.addActionListener(this);
        signUpButton.addMouseListener(this);

        panel=new JPanel(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(270, 130, 500, 500);
        panel.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED,Color.WHITE, Color.lightGray));

        panel.add(usernameLabel);
        panel.add(usernameTextField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(logInButton);
        panel.add(signUpButton);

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

            String username=usernameTextField.getText();
            char[] password=passwordField.getPassword();
            

            BufferedReader br=null;
            String line;
            String[] text;
            boolean isValid=false;
            char[] temp=null;

            try{

                br=new BufferedReader(new FileReader("./Packages/UserDataFiles/LogInData.txt"));
                while((line=br.readLine())!=null&&!isValid){
                    text=line.split(",");
                    temp=text[1].toCharArray();

                    if(text[0].compareTo(username)==0){
                        if(password.length==temp.length){
                            boolean flag=false;
                            for(int i=0;i<password.length&&!flag;i++){
                                if(password[i]!=temp[i]){
                                    flag=true;
                                }
                            }

                            if(!flag){
                                isValid=true;
                            }
                        }
                    }
                    
                }
                br.close();

                if(isValid){
                    // this.dispose();
                    JOptionPane.showMessageDialog(this, "User exists","ERROR",JOptionPane.INFORMATION_MESSAGE);
                }
                else{
                    JOptionPane.showMessageDialog(this, "Wrong username or password\nTry signing up","Error",JOptionPane.ERROR_MESSAGE);
                }
            }
            catch(FileNotFoundException exc){
                System.out.println("File not found while sigining in user");
            }
            catch(IOException ioexc){
            }
            
            
        }
        else{
            this.dispose();
            UserSignUp userSignUp=new UserSignUp();
        }

        
    }

    @Override
    public void mouseEntered(MouseEvent e){
        if(e.getSource()==logInButton){

            logInButton.setForeground(Color.black);
            logInButton.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.gray, Color.gray));
        }
        else{
            signUpButton.setForeground(Color.black);
            signUpButton.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.gray, Color.gray));
        }
    }

    @Override
    public void mouseExited(MouseEvent e){
        if(e.getSource()==logInButton){

            logInButton.setForeground(Color.gray);
            logInButton.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.white, Color.black));
        }
        else{
            signUpButton.setForeground(Color.gray);
            signUpButton.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.white, Color.black));
        }
    }

    @Override
    public void mousePressed(MouseEvent e){
        logInButton.setBackground(Color.darkGray);
    }

    @Override
    public void mouseReleased(MouseEvent e){
        logInButton.setBackground(Color.white);
    }

    @Override
    public void mouseClicked(MouseEvent e){

    }

}