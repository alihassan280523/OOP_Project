package Packages.Frames;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.MenuItem;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.text.NumberFormat;
import java.text.ParseException;
import javax.swing.Timer;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.border.Border;
import javax.swing.text.MaskFormatter;

public class UserLogIn extends JFrame implements ActionListener,PropertyChangeListener,MouseListener{
    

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
    private JToggleButton toggle;
    private ImageIcon icon;
    private JCheckBox checkBox1;
    private JRadioButton radio1;
    private JRadioButton radio2;  
    private ButtonGroup group;  
    private JComboBox<String> combo;
    private JProgressBar progressBar;
    private JButton fillButton;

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

        password=new JPasswordField(40);
        password.addActionListener(this);

        icon=new ImageIcon("Icon.png");
        toggle=new JToggleButton("Dark",icon,true);
        toggle.addMouseListener(this);
        toggle.setPreferredSize(new Dimension(50,20));
        toggle.setHorizontalTextPosition(AbstractButton.TRAILING);
        toggle.setVerticalTextPosition(AbstractButton.CENTER);

        checkBox1=new JCheckBox("A");
        checkBox1.setForeground(Color.white);

        radio1=new JRadioButton("Male");
        radio2=new JRadioButton("Female");
        group=new ButtonGroup();
        group.add(radio1);
        group.add(radio2);

        String[] animals={"Dog","Cat","Bird"};

        combo=new JComboBox<String>(animals);

        progressBar=new JProgressBar(0,100);
        progressBar.setValue(0);
        progressBar.setBackground(Color.white);
        progressBar.setForeground(Color.CYAN);
        progressBar.setPreferredSize(new Dimension(200,200));
        progressBar.setStringPainted(true);

        fillButton=new JButton("Fill the Bar");
        fillButton.addActionListener(this);
        
        panel2=new JPanel();
        panel2.setBackground(Color.white);
        panel2.add(textField);
        panel2.add(formattedTextField);
        panel2.add(password);
        panel2.add(toggle);
        panel2.add(checkBox1);
        panel2.add(radio1);
        panel2.add(radio2);
        panel2.add(combo);
        panel2.add(progressBar);
        panel2.add(fillButton);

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

        if(e.getSource()==fillButton){
            Timer timer = new Timer(10, null);

             timer.addActionListener(new ActionListener(){

        int counter = 0;

        @Override
        public void actionPerformed(ActionEvent e){

            counter++;
            progressBar.setValue(counter);

            if(counter >= 100){
                timer.stop();
            }
        }
    });

          timer.start();
        }
        else{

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

    }
    
    @Override
    public void propertyChange(PropertyChangeEvent e){
        System.out.println(formattedTextField.getText());
        System.out.println(formattedTextField.getValue());
        formattedTextField.setValue(formattedTextField.getValue());
        System.out.println(formattedTextField.getText());
        System.out.println(formattedTextField.getValue());
    }

    @Override
    public void mouseEntered(MouseEvent e){
    }
    @Override
    public void mouseReleased(MouseEvent e){

    }
    @Override
    public void mouseClicked(MouseEvent e){
        if(panel2.getBackground()==Color.BLACK){
            panel2.setBackground(Color.white);
            toggle.setText("Dark");
        }
        else{

            panel2.setBackground(Color.BLACK);
            toggle.setText("Light");
        }
    }

    @Override
    public void mouseExited(MouseEvent e){

    }

    @Override
    public void mousePressed(MouseEvent e){
        System.out.println("Pressed");
    }

}
