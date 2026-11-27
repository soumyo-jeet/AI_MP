package gui;


import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import utils.Property;

public class Window {
    public static final Font font=new Font("JetBrains Mono", Font.PLAIN, 14);
    JFrame frame;
    JButton run;
    String[] algorithms={"Beam Search","Hill Climbing","Random Restart Hill Climbing"};
    JComboBox<String> algo;
    JTextArea devInfo,report;
    public Window(){
        frame=new JFrame("N Queen Solver");
        frame.setFont(font);
        frame.setSize(1024,650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridBagLayout());
        frame.setLocationRelativeTo(null);
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(5,5,5,5);
        gbc.fill=GridBagConstraints.HORIZONTAL;

        algo=new JComboBox<>(algorithms);
        algo.setFont(font);
        gbc.gridx=0;
        gbc.gridy=0;
        frame.add(algo,gbc);

        run=new JButton("Run");
        //run.addActionListener(this);
        run.setFont(font);
        gbc.gridx=1;
        gbc.gridy=0;
        frame.add(run,gbc);

        gbc.fill=GridBagConstraints.BOTH;
        gbc.weighty=1.0;

        devInfo=new JTextArea();
        devInfo.setFont(font);
        devInfo.setText(Property.getSysInfo());
        devInfo.setEditable(false);
        gbc.gridx=0;
        gbc.gridy=1;
        gbc.weightx=0.2;
        frame.add(new JScrollPane(devInfo),gbc);

        report=new JTextArea("Abol Tabol");
        report.setEditable(false);
        report.setFont(font);
        gbc.gridx=1;
        gbc.gridy=1;
        gbc.weightx=0.8;
        frame.add(new JScrollPane(report),gbc);


        frame.setVisible(true);

    }

}
