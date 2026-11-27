package gui;


import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

import decorators.Logger;
import decorators.RunTimeCalculator;
import strategies.BeamSearching;
import strategies.HillClimbing;
import strategies.RandomRestartHillClimbing;
import systeminterface.INQueens;
import utils.Property;
import utils.AccuracyCalculator;

public class Window implements ActionListener{
    public static final Font font=new Font("Concolas", Font.PLAIN, 14);
    JFrame frame;
    JButton run;
    JLabel tc;
    JTextField testCase;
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
        frame.setResizable(false);
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(5,5,5,5);
        algo = new JComboBox<>(algorithms);
        algo.setFont(font);

        tc = new JLabel("Number of Test Case: ");
        tc.setFont(font);

        testCase = new JTextField(4);
        testCase.setFont(font);

        run = new JButton("Run");
        run.setFont(font);
        run.addActionListener(this);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        top.add(algo);
        top.add(tc);
        top.add(testCase);
        top.add(run);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        frame.add(top, gbc);
        gbc.gridwidth = 1;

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

        report=new JTextArea();
        report.setEditable(false);
        report.setFont(font);
        gbc.gridx=1;
        gbc.gridy=1;
        gbc.weightx=0.8;
        frame.add(new JScrollPane(report),gbc);


        frame.setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent ae){
        if(ae.getActionCommand().equals("Run")){
            try {
                String algoSelected = (String) algo.getSelectedItem();
                String test = testCase.getText();
                if(test.equals("")) throw new Exception();
                StringBuilder runInfo = new StringBuilder(Property.getSysInfo());
                runInfo.append("ALGORITHM\n");
                runInfo.append("Name: ").append(algoSelected);
                runInfo.append("\nTest Cases: ").append(test);
                runInfo.append("\nStatus: ").append("RUNNING\n");
                devInfo.setText(String.valueOf(runInfo));
                if(algoSelected.equals(algorithms[0])){
                    INQueens solver = new Logger(new RunTimeCalculator(new BeamSearching(500)));
                    AccuracyCalculator.accuracyScore(solver, Integer.parseInt(test));
                } else if (algoSelected.equals(algorithms[1])) {
                    INQueens solver = new Logger(new RunTimeCalculator(new HillClimbing()));
                    AccuracyCalculator.accuracyScore(solver, Integer.parseInt(test));
                }else{
                    INQueens solver = new Logger(new RunTimeCalculator(new RandomRestartHillClimbing()));
                    AccuracyCalculator.accuracyScore(solver, Integer.parseInt(test));
                }
            } catch (Exception e) {
                System.out.println("Error");
            }

        }
    }
    private static void setLookAndFeel() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception e) {
            // If Nimbus isn't available, Swing keeps the default look
        }
    }
}

