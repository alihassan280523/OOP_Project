package Packages.Frames;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.EtchedBorder;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame implements ActionListener{
    
    private JPanel panel;
    private JPanel sidePanel;
    private JPanel panel3;
    private JPanel miniSidePanel;
    private JButton openSidePanel;
    private JButton closeSidePanel;

    public Dashboard(){
        
        openSidePanel=new JButton("Open");
        openSidePanel.setFocusable(false);
        openSidePanel.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED, Color.white, Color.black, Color.BLACK, Color.lightGray));
        openSidePanel.setBounds(3,10,40,25);
        openSidePanel.addActionListener(this);

        closeSidePanel=new JButton("Close");
        closeSidePanel.setFocusable(false);
        closeSidePanel.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED, Color.white, Color.black, Color.BLACK, Color.lightGray));
        closeSidePanel.setBounds(130,20,50,30);
        closeSidePanel.addActionListener(this);

        panel=new JPanel(null);
        panel.setBackground(Color.lightGray);
        panel.setBounds(50, 0, 1024, 1194);


        miniSidePanel=new JPanel(null);
        miniSidePanel.setBackground(Color.lightGray);
        miniSidePanel.setBounds(0, 0, 50, 1194);
        // miniSidePanel.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED, Color.black, Color.black, null, Color.black));
        miniSidePanel.setBorder(BorderFactory.createLineBorder(Color.black, 1, true));
        // miniSidePanel.setVisible(true);
        miniSidePanel.add(openSidePanel);

        sidePanel=new JPanel(null);
        sidePanel.setBounds(0,0,200,1194);
        sidePanel.setBackground(Color.DARK_GRAY);
        sidePanel.setVisible(false);
        sidePanel.add(closeSidePanel);

        panel3=new JPanel(null);
        panel3.setBounds(200,0,824,1194);
        panel3.setBackground(Color.lightGray);
        panel3.setVisible(false);

        setSize(1024,1194);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(Color.darkGray);
        setLayout(null);
        add(panel);
        add(sidePanel);
        add(panel3);
        add(miniSidePanel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        // button.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED,  Color.white, Color.black, Color.BLACK, Color.lightGray));

        
        // remove(panel);
        if(e.getSource()==openSidePanel){

            panel.setVisible(false);
            miniSidePanel.setVisible(false);
            sidePanel.setVisible(true);
            panel3.setVisible(true);
        }
        else{
            sidePanel.setVisible(false);
            panel3.setVisible(false);
            miniSidePanel.setVisible(true);
            panel.setVisible(true);
        }

        System.out.println("Removed");
    }
}
