package com.school42.header.settings;

import javax.swing.*;
import java.awt.*;

public class HeaderSettingsPanel {

    private JPanel mainPanel;
    private JTextField loginField;
    private JTextField emailField;
    private JCheckBox autoInsertCheckbox;
    private JCheckBox autoUpdateCheckbox;

    public HeaderSettingsPanel() {
        buildUI();
        loadFromSettings();
    }

    private void buildUI() {
        mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 6, 6, 6);

        // Title
        JLabel title = new JLabel("42 School Header Settings");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 14f));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(title, gbc);

        // Separator
        gbc.gridy = 1; gbc.gridwidth = 2;
        mainPanel.add(new JSeparator(), gbc);

        // Login
        gbc.gridwidth = 1;
        gbc.gridy = 2; gbc.gridx = 0; gbc.weightx = 0;
        mainPanel.add(new JLabel("Login:"), gbc);
        loginField = new JTextField(20);
        gbc.gridx = 1; gbc.weightx = 1.0;
        mainPanel.add(loginField, gbc);

        // Email
        gbc.gridy = 3; gbc.gridx = 0; gbc.weightx = 0;
        mainPanel.add(new JLabel("Email:"), gbc);
        emailField = new JTextField(20);
        gbc.gridx = 1; gbc.weightx = 1.0;
        mainPanel.add(emailField, gbc);

        // Auto-insert checkbox
        autoInsertCheckbox = new JCheckBox("Automatically insert header on new .c and .h files");
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2; gbc.weightx = 0;
        mainPanel.add(autoInsertCheckbox, gbc);

        // Auto-update checkbox
        autoUpdateCheckbox = new JCheckBox("Auto-update 'updated_at' timestamp on save");
        gbc.gridy = 5;
        mainPanel.add(autoUpdateCheckbox, gbc);

        // Preview label
        gbc.gridy = 6; gbc.gridwidth = 2;
        JLabel previewLabel = new JLabel("Header preview:");
        previewLabel.setFont(previewLabel.getFont().deriveFont(Font.BOLD));
        mainPanel.add(previewLabel, gbc);

        // Preview area
        JTextArea preview = new JTextArea(
                "/* ************************************************************************** */\n" +
                "/*                                                                            */\n" +
                "/*                                                        :::      ::::::::   */\n" +
                "/* filename.c                                            :+:      :+:    :+:  */\n" +
                "/*                                                    +:+ +:+         +:+     */\n" +
                "/* By: login <login@student.42.fr>                  +#+  +:+       +#+        */\n" +
                "/*                                                +#+#+#+#+#+   +#+            */\n" +
                "/* Created: 2024/01/01 00:00:00 by login           #+#    #+#                */\n" +
                "/* Updated: 2024/01/01 00:00:00 by login          ###   ########.fr          */\n" +
                "/*                                                                            */\n" +
                "/* ************************************************************************** */",
                11, 80
        );
        preview.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
        preview.setEditable(false);
        preview.setBackground(UIManager.getColor("Panel.background"));
        preview.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        gbc.gridy = 7; gbc.weightx = 1.0; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(new JScrollPane(preview), gbc);
    }

    private void loadFromSettings() {
        HeaderSettings s = HeaderSettings.getInstance();
        loginField.setText(s.getLogin());
        emailField.setText(s.getEmail());
        autoInsertCheckbox.setSelected(s.isAutoInsertOnCreate());
        autoUpdateCheckbox.setSelected(s.isAutoUpdateOnSave());
    }

    public JPanel getPanel() { return mainPanel; }
    public String getLogin() { return loginField.getText().trim(); }
    public String getEmail() { return emailField.getText().trim(); }
    public boolean isAutoInsert() { return autoInsertCheckbox.isSelected(); }
    public boolean isAutoUpdate() { return autoUpdateCheckbox.isSelected(); }
    public void setLogin(String v) { loginField.setText(v); }
    public void setEmail(String v) { emailField.setText(v); }
    public void setAutoInsert(boolean v) { autoInsertCheckbox.setSelected(v); }
    public void setAutoUpdate(boolean v) { autoUpdateCheckbox.setSelected(v); }
}
