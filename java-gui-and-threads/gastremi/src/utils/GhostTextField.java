/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

/**
 *
 * @author pavex
 */
public class GhostTextField extends FocusAdapter {
    private final JTextField textField;
    private final String ghostText;
    private final Color ghostColor = Color.GRAY;
    private final Color normalColor = Color.BLACK;
    
    public GhostTextField(JTextField textField, String ghostText) {
        this.textField = textField;
        this.ghostText = ghostText;
        this.textField.setText(ghostText);
        this.textField.setForeground(ghostColor);
        this.textField.addFocusListener(this);
    }
    
    @Override
    public void focusGained(FocusEvent e) {
        if (textField.getText().equals(ghostText)) {
            textField.setText("");
            textField.setForeground(normalColor);
        }
    }
    
    @Override
    public void focusLost(FocusEvent e) {
        if (textField.getText().isEmpty()) {
            textField.setText(ghostText);
            textField.setForeground(ghostColor);
        }
    }
}
