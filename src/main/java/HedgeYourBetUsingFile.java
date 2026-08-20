/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 23001295
 */
import com.mycompany.hedgeyourbet.HedgeYourBet;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class HedgeYourBetUsingFile extends HedgeYourBet {
    private int previousScore = 0;
    private final String fileName = "score.txt";

    public HedgeYourBetUsingFile() {
        super();
        loadPreviousScore();
        JOptionPane.showMessageDialog(this, "Previous Score: " + previousScore);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        super.actionPerformed(e);
        if(currentQuestion == questions.length) {
            saveScore(score);
        }
    }

    private void loadPreviousScore() {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            previousScore = Integer.parseInt(br.readLine());
        } catch (Exception ex) {
            previousScore = 0; // default if file not found
        }
    }

    private void saveScore(int score) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write(String.valueOf(score));
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new HedgeYourBetUsingFile();
    }
}


