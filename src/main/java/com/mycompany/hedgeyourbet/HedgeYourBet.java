/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hedgeyourbet;

/**
 *
 * @author 23001295
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HedgeYourBet extends JFrame implements ActionListener {
    private JCheckBox option1, option2, option3;
    private JButton submitButton;
    private JLabel questionLabel, scoreLabel;
    public int currentQuestion = 0;
    public int score = 0;

    // Example questions and correct answers
    public String[] questions = {
        "Which state has Hollywood?",
        "Which state is famous for oranges?",
        "Which state has Niagara Falls?",
        "Which state has Disney World?",
        "Which state has Silicon Valley?"
    };

    private String[] correctAnswers = {
        "California", "Florida", "New York", "Florida", "California"
    };

    public HedgeYourBet() {
        setLayout(new FlowLayout());
        questionLabel = new JLabel(questions[currentQuestion]);
        add(questionLabel);

        option1 = new JCheckBox("California");
        option2 = new JCheckBox("Florida");
        option3 = new JCheckBox("New York");

        add(option1);
        add(option2);
        add(option3);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);
        add(submitButton);

        scoreLabel = new JLabel("Score: 0");
        add(scoreLabel);

        setSize(400,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int selected = 0;
        boolean correctSelected = false;

        if(option1.isSelected()) {
            selected++;
            if(correctAnswers[currentQuestion].equals("California")) correctSelected = true;
        }
        if(option2.isSelected()) {
            selected++;
            if(correctAnswers[currentQuestion].equals("Florida")) correctSelected = true;
        }
        if(option3.isSelected()) {
            selected++;
            if(correctAnswers[currentQuestion].equals("New York")) correctSelected = true;
        }

        if(correctSelected) {
            if(selected == 1) score += 5;
            else if(selected == 2) score += 2;
            else if(selected == 3) score += 1;
        }

        currentQuestion++;
        if(currentQuestion < questions.length) {
            questionLabel.setText(questions[currentQuestion]);
            option1.setSelected(false);
            option2.setSelected(false);
            option3.setSelected(false);
        } else {
            String message;
            if(score > 21) message = "Fantastic!";
            else if(score > 15) message = "Very good";
            else message = "OK";

            JOptionPane.showMessageDialog(this, "Final Score: " + score + "\n" + message);
            scoreLabel.setText("Score: " + score);
            submitButton.setEnabled(false);
        }
    }

    public static void main(String[] args) {
        new HedgeYourBet();
    }
}

