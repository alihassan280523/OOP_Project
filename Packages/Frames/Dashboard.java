package Packages.Frames;

import javax.swing.*;
import javax.swing.border.EtchedBorder;

import java.awt.*;

public class Dashboard extends JFrame{
    
    JPanel panel;

    public Dashboard(){
        
        panel=new JPanel(null);
        panel.setBackground(Color.white);
        panel.setBounds(270, 130, 500, 500);
        panel.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED,Color.WHITE, Color.lightGray));

        setSize(1024,1194);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(Color.darkGray);
        setLayout(null);
        add(panel);
        setVisible(true);
    }
}
