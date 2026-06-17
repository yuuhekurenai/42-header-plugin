package com.school42.header.settings;

import com.school42.header.norminette.NorminetteDetector;

import javax.swing.*;
import java.awt.*;

public class HeaderSettingsPanel {

    private JPanel     mainPanel;
    private JTextField loginField;
    private JTextField emailField;
    private JCheckBox  autoInsertCheckbox;
    private JCheckBox  autoUpdateCheckbox;
    private JCheckBox  norminetteCheckbox;
    private JTextField norminettePathField;
    private JLabel     norminetteStatusLabel;

    public HeaderSettingsPanel() {
        buildUI();
        loadFromSettings();
        checkNorminetteAsync();
    }

    private void buildUI() {
        mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill    = GridBagConstraints.HORIZONTAL;
        c.insets  = new Insets(5, 8, 5, 8);
        c.weightx = 0;

        int row = 0;

        // === HEADER SECTION ===
        c.gridx = 0; c.gridy = row++; c.gridwidth = 2;
        mainPanel.add(sectionLabel("Header Settings"), c);

        c.gridwidth = 2; c.gridy = row++;
        mainPanel.add(new JSeparator(), c);

        c.gridwidth = 1; c.gridy = row; c.gridx = 0;
        mainPanel.add(new JLabel("Login:"), c);
        loginField = new JTextField(22);
        c.gridx = 1; c.weightx = 1.0;
        mainPanel.add(loginField, c);
        c.weightx = 0; row++;

        c.gridy = row; c.gridx = 0;
        mainPanel.add(new JLabel("Email:"), c);
        emailField = new JTextField(22);
        c.gridx = 1; c.weightx = 1.0;
        mainPanel.add(emailField, c);
        c.weightx = 0; row++;

        autoInsertCheckbox = new JCheckBox("Auto-insert header when creating new files");
        c.gridy = row++; c.gridx = 0; c.gridwidth = 2;
        mainPanel.add(autoInsertCheckbox, c);

        autoUpdateCheckbox = new JCheckBox("Auto-update 'Updated:' timestamp on save");
        c.gridy = row++; c.gridwidth = 2;
        mainPanel.add(autoUpdateCheckbox, c);

        // === NORMINETTE SECTION ===
        c.gridy = row++; c.gridwidth = 2; c.insets = new Insets(14, 8, 5, 8);
        mainPanel.add(sectionLabel("Norminette"), c);
        c.insets = new Insets(5, 8, 5, 8);

        c.gridy = row++;
        mainPanel.add(new JSeparator(), c);

        norminetteCheckbox = new JCheckBox("Enable Norminette checking on .c and .h files");
        c.gridy = row++;
        mainPanel.add(norminetteCheckbox, c);

        // Status starts as "Checking..." - filled in by background thread
        norminetteStatusLabel = new JLabel("<html><font color='gray'>Checking norminette...</font></html>");
        c.gridy = row++;
        mainPanel.add(norminetteStatusLabel, c);

        c.gridwidth = 1; c.gridy = row; c.gridx = 0;
        mainPanel.add(new JLabel("Norminette path:"), c);

        JPanel pathPanel = new JPanel(new BorderLayout(4, 0));
        norminettePathField = new JTextField();
        norminettePathField.setToolTipText("Leave empty to auto-detect from PATH");
        JButton browseBtn = new JButton("Browse...");
        browseBtn.addActionListener(e -> browseForNorminette());
        pathPanel.add(norminettePathField, BorderLayout.CENTER);
        pathPanel.add(browseBtn, BorderLayout.EAST);
        c.gridx = 1; c.weightx = 1.0;
        mainPanel.add(pathPanel, c);
        c.weightx = 0; row++;

        JLabel hint = new JLabel("<html><i>Leave path empty to auto-detect. " +
                "Install with: <code>pip3 install norminette</code></i></html>");
        hint.setForeground(Color.GRAY);
        c.gridy = row++; c.gridx = 0; c.gridwidth = 2;
        mainPanel.add(hint, c);

        c.gridy = row; c.weighty = 1.0;
        c.fill = GridBagConstraints.BOTH;
        mainPanel.add(new JPanel(), c);
    }

    /** Runs norminette detection in background so the UI never blocks. */
    private void checkNorminetteAsync() {
        NorminetteDetector.resetCache();
        new Thread(() -> {
            boolean found = NorminetteDetector.isInstalled();
            String path   = NorminetteDetector.findNorminette();
            SwingUtilities.invokeLater(() -> {
                if (found) {
                    norminetteStatusLabel.setText(
                            "<html><font color='green'>&#10003; Norminette found: <code>"
                            + path + "</code></font></html>");
                } else {
                    norminetteStatusLabel.setText(
                            "<html><font color='red'>&#10007; Norminette not found. " +
                            "Run: <code>pip3 install norminette</code></font></html>");
                }
            });
        }, "norminette-detect").start();
    }

    private void browseForNorminette() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select norminette executable");
        if (chooser.showOpenDialog(mainPanel) == JFileChooser.APPROVE_OPTION) {
            norminettePathField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private JLabel sectionLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(lbl.getFont().deriveFont(Font.BOLD, 13f));
        return lbl;
    }

    private void loadFromSettings() {
        HeaderSettings s = HeaderSettings.getInstance();
        loginField.setText(s.getLogin());
        emailField.setText(s.getEmail());
        autoInsertCheckbox.setSelected(s.isAutoInsertOnCreate());
        autoUpdateCheckbox.setSelected(s.isAutoUpdateOnSave());
        norminetteCheckbox.setSelected(s.isNorminetteEnabled());
        norminettePathField.setText(s.getNorminettePath());
    }

    public JPanel  getPanel()          { return mainPanel; }
    public String  getLogin()          { return loginField.getText().trim(); }
    public String  getEmail()          { return emailField.getText().trim(); }
    public boolean isAutoInsert()      { return autoInsertCheckbox.isSelected(); }
    public boolean isAutoUpdate()      { return autoUpdateCheckbox.isSelected(); }
    public boolean isNorminette()      { return norminetteCheckbox.isSelected(); }
    public String  getNorminettePath() { return norminettePathField.getText().trim(); }

    public void setLogin(String v)          { loginField.setText(v); }
    public void setEmail(String v)          { emailField.setText(v); }
    public void setAutoInsert(boolean v)    { autoInsertCheckbox.setSelected(v); }
    public void setAutoUpdate(boolean v)    { autoUpdateCheckbox.setSelected(v); }
    public void setNorminette(boolean v)    { norminetteCheckbox.setSelected(v); }
    public void setNorminettePath(String v) { norminettePathField.setText(v); }
}
