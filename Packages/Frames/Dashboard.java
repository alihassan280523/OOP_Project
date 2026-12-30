package Packages.Frames;

import javax.swing.*;
import javax.swing.border.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Dashboard extends JFrame implements ActionListener{
    
    private JPanel panel;
    private JPanel sidePanel;
    private JPanel panel3;
    private JPanel miniSidePanel;
    private JPanel cashPanel;
    private JButton openSidePanel;
    private JButton closeSidePanel;
    private JLabel dashboardHeadingLabel;
    private JLabel balanceLabel;
    private JLabel balanceHeadingLabel;
    private JButton eyeIconButton;
    private JButton eyeIconButton2;
    private JLabel recentTransactionsHeadingLabel;
    private Font headingFont;
    private Font balanceFont;
    private JTable recentTransactionsTable;
    private JScrollPane scrollPane;

    Integer balance=415200;

    public Dashboard(){

        headingFont=new Font(Font.SANS_SERIF,Font.BOLD,30);
        balanceFont=new Font(Font.SANS_SERIF,Font.BOLD,25);

        dashboardHeadingLabel=new JLabel("Dashboard");
        dashboardHeadingLabel.setFont(headingFont);
        dashboardHeadingLabel.setBounds(60, 20, 200, 30);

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
        
        balanceLabel=new JLabel("*******");
        balanceLabel.setFont(balanceFont);
        balanceLabel.setBounds(20,60,100,30);

        ImageIcon icon=new ImageIcon("./Icons/EyeIcon.png");
        ImageIcon icon2=new ImageIcon("./Icons/EyeIcon2.png");

        eyeIconButton=new JButton(icon);
        eyeIconButton.setBounds(240,100,50,50);
        eyeIconButton.setFocusable(false);
        eyeIconButton.setBorder(null);
        eyeIconButton.addActionListener(this);

        eyeIconButton2=new JButton(icon2);
        eyeIconButton2.setBounds(240,100,50,50);
        eyeIconButton2.setFocusable(false);
        eyeIconButton2.setBorder(null);
        eyeIconButton2.addActionListener(this);

        balanceHeadingLabel=new JLabel("Balance");
        balanceHeadingLabel.setFont(new Font(Font.SANS_SERIF,Font.PLAIN,20));
        balanceHeadingLabel.setBounds(20,20,100,30);
        
        recentTransactionsHeadingLabel=new JLabel("Recent Transactions");
        recentTransactionsHeadingLabel.setFont(headingFont);
        recentTransactionsHeadingLabel.setBounds(60,300,350,30);

        String[] coloumnHeadings={"Receiver","Amount","Date"};
        Object[][] data={
            {"Ali Hassan","25000","2023/4/12"},
            {"Ali Hassan","25000","2023/4/12"},
            {"Ali Hassan","25000","2023/4/12"},
        };

        recentTransactionsTable=new JTable(data,coloumnHeadings){
            public boolean isCellEditable(int row,int column){
                return false;
            }
        };


        recentTransactionsTable.setFillsViewportHeight(true);
        recentTransactionsTable.getTableHeader().setFont(new Font(Font.SANS_SERIF,Font.BOLD,17));
        recentTransactionsTable.setFont(new Font(Font.SANS_SERIF,Font.PLAIN,12));
        recentTransactionsTable.setIntercellSpacing(new Dimension(20, 1));  // 20 px between columns, 1 px between rows
        recentTransactionsTable.setRowHeight(recentTransactionsTable.getRowHeight() + 10);    // taller rows
        recentTransactionsTable.setShowGrid(true);
        recentTransactionsTable.setGridColor(Color.LIGHT_GRAY);

        recentTransactionsTable.setShowGrid(true);
        // recentTransactionsTable.setBounds(60,350,1024,1194);

        scrollPane=new JScrollPane(recentTransactionsTable);
        scrollPane.setBounds(60,350,800,370);

        cashPanel=new JPanel(null);
        cashPanel.setBounds(60,80,300,180);
        cashPanel.setBackground(Color.MAGENTA);
        cashPanel.add(balanceHeadingLabel);
        cashPanel.add(balanceLabel);
        cashPanel.add(eyeIconButton);

        panel=new JPanel(null);
        panel.setBackground(Color.lightGray);
        panel.setBounds(50, 0, 1024, 1194);
        panel.add(dashboardHeadingLabel);
        panel.add(cashPanel);
        // panel.add(recentTransactionsHeadingLabel);
        panel.add(scrollPane);


        miniSidePanel=new JPanel(null);
        miniSidePanel.setBackground(Color.lightGray);
        miniSidePanel.setBounds(0, 0, 50, 1194);
        miniSidePanel.setBorder(BorderFactory.createLineBorder(Color.black, 1, true));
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
            panel3.add(dashboardHeadingLabel);
            panel3.add(cashPanel);
            panel3.add(recentTransactionsHeadingLabel);
            scrollPane.setBounds(60,350,700,370);
            panel3.add(scrollPane);
            panel3.setVisible(true);
        }
        else if(e.getSource()==closeSidePanel){
            sidePanel.setVisible(false);
            panel3.setVisible(false);
            miniSidePanel.setVisible(true);
            panel.add(dashboardHeadingLabel);
            panel.add(cashPanel);
            panel.add(recentTransactionsHeadingLabel);
            scrollPane.setBounds(60,350,800,370);
            panel.add(scrollPane);
            panel.setVisible(true);
        }
        else if(e.getSource()==eyeIconButton){
            balanceLabel.setText(Integer.toString(balance));
            eyeIconButton.setVisible(false);
            cashPanel.remove(eyeIconButton);
            cashPanel.add(eyeIconButton2);
            eyeIconButton2.setVisible(true);
        }
        else{
            eyeIconButton2.setVisible(false);
            cashPanel.remove(eyeIconButton2);
            cashPanel.add(eyeIconButton);
            eyeIconButton.setVisible(true);
            balanceLabel.setText("*******");
        }

        System.out.println("Removed");
    }
}
