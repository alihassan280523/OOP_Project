package Packages.Frames;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.*;
import javax.swing.border.EtchedBorder;

public class AccountRegistration extends JFrame implements ActionListener{

    private JPanel panel;
    private Font headingFont;
    private Font plainTextFont;
    private Font textFieldsFont;
    private Font buttonFont;
    private JLabel headingLabel;
    private JLabel accountLabel;
    private JRadioButton currentRadio;
    private JRadioButton savingRadio;
    private ButtonGroup accountTypeGroup;
    private JLabel usernameLabel;
    private JTextField usernameTextField;
    private JLabel passwordLabel;
    private JPasswordField passwordField;
    private JLabel confirmPasswordLabel;
    private JPasswordField confirmPasswordField;
    private JButton createButton;
    private JButton backButton;
    private String line;


    public AccountRegistration(String line){
        this.line=line;
        headingFont=new Font(Font.SANS_SERIF,Font.BOLD,30);
        plainTextFont=new Font(Font.SANS_SERIF,Font.PLAIN,24);
        textFieldsFont=new Font(Font.SANS_SERIF,Font.PLAIN,22);
        buttonFont=new Font(Font.SANS_SERIF,Font.PLAIN,20);

        headingLabel=new JLabel("Account Information");
        headingLabel.setFont(headingFont);
        headingLabel.setBounds(80,0,350,80);

        accountLabel=new JLabel("Account Type");
        accountLabel.setFont(plainTextFont);
        accountLabel.setBounds(50,120,180, 60);

        currentRadio=new JRadioButton("Current");
        currentRadio.setFont(plainTextFont);
        currentRadio.setBounds(50, 170, 150, 30);
        
        savingRadio=new JRadioButton("Savings");
        savingRadio.setFont(plainTextFont);
        savingRadio.setBounds(180, 170, 150, 30);

        accountTypeGroup=new ButtonGroup();
        accountTypeGroup.add(currentRadio);
        accountTypeGroup.add(savingRadio);

        usernameLabel=new JLabel("Username");
        usernameLabel.setFont(plainTextFont);
        usernameLabel.setBounds(50,225,140, 20);
        usernameLabel.setLabelFor(usernameTextField);

        usernameTextField=new JTextField();
        usernameTextField.setBounds(50, 255, 400, 35);
        usernameTextField.setFont(textFieldsFont);
        usernameTextField.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.black, Color.darkGray));

        passwordLabel=new JLabel("Password");
        passwordLabel.setFont(plainTextFont);
        passwordLabel.setBounds(50,320,140, 20);
        passwordLabel.setLabelFor(passwordField);

        passwordField=new JPasswordField();
        passwordField.setBounds(50, 345, 400, 35);
        passwordField.setFont(textFieldsFont);
        passwordField.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.black, Color.darkGray));

        confirmPasswordLabel=new JLabel("Confirm Password");
        confirmPasswordLabel.setFont(plainTextFont);
        confirmPasswordLabel.setBounds(50,410,180, 20);
        
        confirmPasswordField=new JPasswordField();
        confirmPasswordField.setBounds(50, 435, 400, 35);
        confirmPasswordField.setFont(textFieldsFont);
        confirmPasswordField.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.black, Color.darkGray));
        confirmPasswordLabel.setLabelFor(confirmPasswordField);

        createButton=new JButton("Create");
        createButton.setFont(buttonFont);
        createButton.setBounds(370,500,100,50);
        createButton.addActionListener(this);

        backButton=new JButton("Back");
        backButton.setFont(buttonFont);
        backButton.setBounds(30,500,100,50);
        backButton.addActionListener(this);

        panel=new JPanel(null);
        panel.setBackground(Color.white);
        panel.setBounds(270, 30, 500, 600);
        panel.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED,Color.black, Color.lightGray));

        panel.add(headingLabel);
        panel.add(accountLabel);
        panel.add(currentRadio);
        panel.add(savingRadio);
        panel.add(usernameLabel);
        panel.add(usernameTextField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(confirmPasswordLabel);
        panel.add(confirmPasswordField);
        panel.add(createButton);
        panel.add(backButton);

        setSize(1024,1194);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(Color.darkGray);
        setLayout(null);
        setVisible(true);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        boolean isValid=false;
        char[] p1=passwordField.getPassword();
        char[] p2=confirmPasswordField.getPassword();

        if(e.getSource()==createButton){
            if(!currentRadio.isSelected()&&!savingRadio.isSelected()){
                JOptionPane.showMessageDialog(this,"Please select an account","ERROR",JOptionPane.ERROR_MESSAGE);
            }  
             else if(usernameTextField.getText().compareTo("")==0){
                JOptionPane.showMessageDialog(this,"Please Enter Username","ERROR",JOptionPane.ERROR_MESSAGE);
             }
             else if(p1.length==0){
                JOptionPane.showMessageDialog(this,"Please Enter Password","ERROR",JOptionPane.ERROR_MESSAGE);
             }
             else if(p2.length==0){
                JOptionPane.showMessageDialog(this,"Please Confirm Password","ERROR",JOptionPane.ERROR_MESSAGE);
             }
             else{
                if(p1.length!=p2.length){
                    JOptionPane.showMessageDialog(this, "Passowrd did not match","Error",JOptionPane.ERROR_MESSAGE);
                }
                else{
                    boolean isIdentical=true;
                    for(int i=0;i<p1.length&&isIdentical;i++){
                        if(p1[i]!=p2[i]){
                            JOptionPane.showMessageDialog(this, "Passowrd did not macth","ERROR",JOptionPane.ERROR_MESSAGE);
                            isIdentical=false;
                        }
                    }

                    if(isIdentical){
                        isValid=true;
                    }
                }
             }

             if(isValid){
                BufferedWriter bw=null;
                try{

                    bw=new BufferedWriter(new FileWriter("./Packages/UserDataFiles/UserData.txt",true));
                    line+=usernameTextField.getText()+","+new String(p1);
                    bw.write(line);
                    bw.newLine();
                    bw.close();

                    bw=new BufferedWriter(new FileWriter("./Packages/UserDataFiles/LogInData.txt",true));
                    String[] data=line.split(",");
                    bw.write(data[5]+","+data[6]);
                    bw.newLine();
                    bw.close();
                }
                catch(IOException exc){

                }

                JOptionPane.showMessageDialog(this, "Account Created");
                this.dispose();
                new UserLogIn();
             }
        }
        else{
            this.dispose();
            new UserSignUp();
        }
    }
}
