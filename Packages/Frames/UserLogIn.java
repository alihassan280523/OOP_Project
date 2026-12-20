package Packages.Frames;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.MenuItem;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.text.NumberFormat;
import java.text.ParseException;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.text.MaskFormatter;

public class UserLogIn extends JFrame implements ActionListener,PropertyChangeListener{
    

    private JPanel panel1;
    private JPanel panel2;
    private JPanel header;
    private JLabel label;
    private JMenuBar menuBar;
    private JMenu menu;
    private JMenuItem item;
    private JTextField textField;
    private JFormattedTextField formattedTextField;
    private JPasswordField password;

    public UserLogIn(){

        panel1=new JPanel();
        panel1.setBackground(Color.red);
        panel1.setPreferredSize(new Dimension(130,400));

        textField=new JTextField("Enter your name: ");
        textField.setColumns(15);
        textField.setForeground(Color.BLUE);
        textField.setBackground(Color.black);
        textField.setHorizontalAlignment(JTextField.TRAILING);

        MaskFormatter format=null;
        try{
            format=new MaskFormatter("####/##/##");
        }
        catch(ParseException e){

        }

        formattedTextField=new JFormattedTextField(format);
        formattedTextField.setColumns(30);
        formattedTextField.setText("");
        formattedTextField.setValue("");
        formattedTextField.addPropertyChangeListener("value",this);
        formattedTextField.setCaretPosition(JTextField.LEADING);

        password=new JPasswordField(30);
        password.addActionListener(this);

        panel2=new JPanel();
        panel2.setBackground(Color.BLUE);
        panel2.add(textField);
        panel2.add(formattedTextField);
        panel2.add(password);

        label=new JLabel("Bank Management System");
        label.setForeground(Color.white);
        label.setFont(new Font("Times New Roman",Font.BOLD,20));
        label.setBounds(170,10,300,20);
        Integer.valueOf(1);
        header=new JPanel(null);
        header.setBackground(Color.DARK_GRAY);
        header.setPreferredSize(new Dimension(600,40));
        header.add(label);
        

        menu=new JMenu("Home");
        item=new JMenuItem("Home");
        item.addActionListener(this);
        menu.add(item);
        menuBar=new JMenuBar();
        menuBar.add(menu);

        setSize(600,450);
        setTitle("My App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setJMenuBar(menuBar);

        add(panel1,BorderLayout.WEST);
        add(panel2,BorderLayout.CENTER);
        add(header,BorderLayout.NORTH);

        setVisible(true);
        

    }

    @Override
    public void actionPerformed(ActionEvent e){
        char[] correctPassword={'Q','w','e','r','t','y','@','3','v','s'};

        char[] actualPassword=password.getPassword();

        if(correctPassword.length!=actualPassword.length){
            System.out.println("Invalid Passowrd");
            return;
        }
        else{
            for(int i=0;i<correctPassword.length;i++){
                if(actualPassword[i]!=correctPassword[i]){
                    System.out.println("Invalid Password");
                    return;
                }
            }
        }

        System.out.println("Valid Password");

    }
    
    @Override
    public void propertyChange(PropertyChangeEvent e){
        System.out.println(formattedTextField.getText());
        System.out.println(formattedTextField.getValue());
        formattedTextField.setValue(formattedTextField.getValue());
        System.out.println(formattedTextField.getText());
        System.out.println(formattedTextField.getValue());
    }

}
