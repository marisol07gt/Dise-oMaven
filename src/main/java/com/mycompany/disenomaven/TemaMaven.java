/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.disenomaven;

import javax.swing.JFrame;
 import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.event.ActionEvent;
import javax.swing.*;

/**
 *
 * @author M. Tovar
 */
public class TemaMaven extends JFrame {


    private boolean darkMode = false;

    public TemaMaven() {
        setTitle("Tema con FlatLaf");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnCambiar = new JButton("Cambiar Tema");
        btnCambiar.addActionListener((ActionEvent e) -> cambiarTema());

        add(btnCambiar);

        setVisible(true);
    }

    private void cambiarTema() {
        darkMode = !darkMode;
        try {
            if (darkMode) {
                FlatDarkLaf.setup();
            } else {
                FlatLightLaf.setup();
            }
            SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception ex) {
            System.out.println("Error al cambiar tema");
        }
    }

    public static void main(String[] args) {
        FlatLightLaf.setup(); // Tema inicial
        TemaMaven temaMaven = new TemaMaven();
    }
}
