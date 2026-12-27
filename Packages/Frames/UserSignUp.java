package Packages.Frames;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingWorker;
import javax.swing.border.EtchedBorder;
import javax.swing.text.MaskFormatter;

public class UserSignUp extends JFrame implements ActionListener{
    class Task extends SwingWorker<Void,Void>{

        boolean done=false;
    @Override
    public Void doInBackground(){
        int progress=0;
        // setProgress(0);
        while(progress<100){
            try{
                Thread.sleep(10);
            }
            catch(InterruptedException exc){

            }

            progress++;
            // setProgress(progress);
        }

        return null;
    }

    @Override
    public void done(){
        nextButton.setEnabled(true);
        setCursor(null);
        dispose();
        new AccountRegistration(line);
    }
}
    private JPanel panel;
    private JLabel headingLabel;
    private JLabel firstNameLabel;
    private JTextField firstNameTextField;
    private JLabel lastNameLabel;
    private JTextField lastNameTextField;
    private JLabel phoneNumberLabel;
    private JFormattedTextField phoneNumberTextField;
    private MaskFormatter phoneFormat;
    private MaskFormatter cnicFormat;
    private JLabel cnicLabel;
    private JFormattedTextField cnicTextField;
    private JLabel genderLabel;
    private JRadioButton maleRadio;
    private JRadioButton femaleRadio;
    private ButtonGroup genderRadioGroup;
    private JButton nextButton;
    private JButton signInButton;
    private Font plainTextfont;
    private Font headingFont;
    private Font textFieldsFont;
    private Font buttonFont;
    private Task task;
    private String line;


    public UserSignUp(){
        plainTextfont=new Font(Font.SANS_SERIF,Font.PLAIN,24);
        headingFont=new Font(Font.SANS_SERIF,Font.BOLD,30);
        textFieldsFont=new Font(Font.SANS_SERIF,Font.PLAIN,22);
        buttonFont=new Font(Font.SANS_SERIF,Font.PLAIN,20);

        try{

            phoneFormat=new MaskFormatter("0###-#######");
            cnicFormat=new MaskFormatter("#####-#######-#");
        }
        catch(ParseException exc){

        }

        genderRadioGroup=new ButtonGroup();
        

        headingLabel=new JLabel("Personal Information");
        headingLabel.setFont(headingFont);
        headingLabel.setBounds(80,0,350,80);


        firstNameLabel=new JLabel("First Name");
        firstNameLabel.setFont(plainTextfont);
        firstNameLabel.setBounds(50,120,140, 20);
        
        
        firstNameTextField=new JTextField();
        firstNameTextField.setBounds(50, 147, 400, 35);
        firstNameTextField.setFont(textFieldsFont);
        firstNameTextField.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.black, Color.darkGray));
        
        lastNameLabel=new JLabel("Last Name");
        lastNameLabel.setFont(plainTextfont);
        lastNameLabel.setBounds(50,210,140, 20);
        
        lastNameTextField=new JTextField();
        lastNameTextField.setBounds(50, 235, 400, 35);
        lastNameTextField.setFont(textFieldsFont);
        lastNameTextField.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.black, Color.darkGray));
        
        phoneNumberLabel=new JLabel("Phone Number");
        phoneNumberLabel.setFont(plainTextfont);
        phoneNumberLabel.setBounds(50,298,200, 20);
        
        phoneNumberTextField=new JFormattedTextField(phoneFormat);
        phoneNumberTextField.setBounds(50, 325, 400, 35);
        phoneNumberTextField.setFont(textFieldsFont);
        phoneNumberTextField.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.black, Color.darkGray));
        
        cnicLabel=new JLabel("CNIC");
        cnicLabel.setFont(plainTextfont);
        cnicLabel.setBounds(50,388,200, 20);
        
        cnicTextField=new JFormattedTextField(cnicFormat);
        cnicTextField.setBounds(50, 415, 400, 35);
        cnicTextField.setFont(textFieldsFont);
        cnicTextField.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED, Color.black, Color.darkGray));
        
        genderLabel=new JLabel("Gender");
        genderLabel.setFont(plainTextfont);
        genderLabel.setBounds(50,480,200, 20);
        
        maleRadio=new JRadioButton("Male");
        maleRadio.setFont(plainTextfont);
        maleRadio.setBounds(50, 510, 100, 30);
        
        femaleRadio=new JRadioButton("Female");
        femaleRadio.setFont(plainTextfont);
        femaleRadio.setBounds(150, 510, 200, 30);


        genderRadioGroup.add(maleRadio);
        genderRadioGroup.add(femaleRadio);

        panel=new JPanel(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(270, 30, 500, 680);
        panel.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED,Color.black, Color.lightGray));


        nextButton=new JButton("Next");
        nextButton.setFont(buttonFont);
        nextButton.setBounds(370,600,100,50);
        nextButton.addActionListener(this);

        signInButton=new JButton("Sign In");
        signInButton.setFont(buttonFont);
        signInButton.setBounds(30,600,100,50);
        signInButton.addActionListener(this);

        panel.add(headingLabel);
        panel.add(firstNameLabel);
        panel.add(firstNameTextField);
        panel.add(lastNameLabel);
        panel.add(lastNameTextField);
        panel.add(phoneNumberLabel);
        panel.add(phoneNumberTextField);
        panel.add(cnicLabel);
        panel.add(cnicTextField);
        panel.add(genderLabel);
        panel.add(maleRadio);
        panel.add(femaleRadio);
        panel.add(nextButton);
        panel.add(signInButton);

        setSize(1024,1194);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(Color.darkGray);
        setLayout(null);
        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource()==signInButton){
            this.dispose();
            new UserLogIn();
        }
        else{
            line=firstNameTextField.getText()+","+lastNameTextField.getText()+",";
            line+=(maleRadio.isSelected()? "Male,":"Female,");
            line+=phoneNumberTextField.getText()+","+cnicTextField.getText()+",";
            nextButton.setEnabled(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            task=new Task();
            task.execute();
        }

        
    }
}
