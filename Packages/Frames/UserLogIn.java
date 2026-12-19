package Packages.Frames;

import java.awt.Color;
import java.awt.MenuItem;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

public class UserLogIn extends JFrame implements ActionListener{
    
    JPanel redPanel=new JPanel();
    JButton button;
    JLabel label;
    Integer count=0;
    JMenuBar menuBar;
    JMenu menu,subMenu;
    JMenuItem menuItem;

    public UserLogIn(){

        menuBar=new JMenuBar();
        menuBar.setBackground(Color.BLACK);

        menu=new JMenu("A Menu");
        menuBar.add(menu);
        menuItem=new JMenuItem("Item 1");
        menuItem.addActionListener(this);
        menu.add(menuItem);
        menu.addSeparator();
        menuItem=new JMenuItem("Item 2");
        menu.add(menuItem);

        menu=new JMenu("Another Menu");
        menuBar.add(menu);

        subMenu=new JMenu("Sub Menu");
        menuItem=new JMenuItem("Sub Item 1");
        subMenu.add(menuItem);

        menu.add(subMenu);


        button=new JButton("Click Me");
        button.setBackground(Color.BLACK);
        button.setBounds(50,50,100,50);
        button.addActionListener(this);
        button.setFocusable(false);
        button.setBorder(BorderFactory.createEtchedBorder());



        label=new JLabel(Integer.toString(count));
        label.setBounds(100,100,50,50);

        redPanel=new JPanel(null);
        redPanel.setBackground(Color.DARK_GRAY);
        redPanel.setBounds(0,0,400,400);
        // redPanel.add(button);
        // redPanel.add(label);

        // setLayout(null);
        setTitle("Java App");
        setSize(300,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(redPanel);
        setJMenuBar(menuBar);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent e){
       redPanel.setBackground(Color.CYAN);
    }
    
    
}
