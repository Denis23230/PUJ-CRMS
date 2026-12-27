package edu.gui.records;

import edu.model.CriminalRecord;
import edu.service.CriminalRecordService;

import javax.swing.*;
import java.awt.*;
import java.util.Optional;

public class EditRecordsWindow extends JFrame {
    private final CriminalRecordService service;
    private CriminalRecord currentRecord;

    private JTextField searchIdField;
    private JTextField nameField;
    private JTextField crimeField;
    private JTextField sentenceField;
    private JComboBox<String> genderComboBox;
    private JTextField nationalityField;
    private JTextField bailStatusField;
    private JTextField jailTermField;

    public EditRecordsWindow() {
        this.service = new CriminalRecordService();

        setTitle("Edit Criminal Records");
        setSize(500, 440);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        searchPanel.add(new JLabel("Record ID:"));
        searchIdField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        searchPanel.add(searchIdField);
        searchPanel.add(searchButton);
        mainPanel.add(searchPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        nameField = new JTextField(20);
        formPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Crime:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        crimeField = new JTextField(20);
        formPanel.add(crimeField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(new JLabel("Sentence (Years):"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        sentenceField = new JTextField(20);
        formPanel.add(sentenceField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        formPanel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        genderComboBox = new JComboBox<>(new String[]{"Male", "Female", "Other", "Unknown"});
        formPanel.add(genderComboBox, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        formPanel.add(new JLabel("Nationality:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        nationalityField = new JTextField(20);
        formPanel.add(nationalityField, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0;
        formPanel.add(new JLabel("Bail Status:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        bailStatusField = new JTextField(20);
        formPanel.add(bailStatusField, gbc);

        gbc.gridx = 0; gbc.gridy = 6; gbc.weightx = 0;
        formPanel.add(new JLabel("Jail Term:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        jailTermField = new JTextField(20);
        formPanel.add(jailTermField, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton updateButton = new JButton("Update Record");
        JButton deleteButton = new JButton("Delete Record");
        JButton clearButton = new JButton("Clear Form");
        JButton exitButton = new JButton("Exit");
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        searchButton.addActionListener(e -> searchRecord());
        updateButton.addActionListener(e -> updateRecord());
        deleteButton.addActionListener(e -> deleteRecord());
        clearButton.addActionListener(e -> clearForm());
        exitButton.addActionListener(e -> this.dispose());
    }

    private void searchRecord() {
        String recordId = searchIdField.getText().trim();
        if (recordId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Record ID to search.", "Search Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Optional<CriminalRecord> found = service.findRecordByAppId(recordId);
        if (found.isPresent()) {
            currentRecord = found.get();
            nameField.setText(currentRecord.getName());
            crimeField.setText(currentRecord.getCrime());
            sentenceField.setText(String.valueOf(currentRecord.getSentenceYears()));
            genderComboBox.setSelectedItem(currentRecord.getGender());
            nationalityField.setText(currentRecord.getNationality());
            bailStatusField.setText(currentRecord.getBailStatus());
            jailTermField.setText(currentRecord.getJailTerm());
        } else {
            currentRecord = null;
            JOptionPane.showMessageDialog(this, "No record found with ID: " + recordId, "Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void updateRecord() {
        if (currentRecord == null) {
            JOptionPane.showMessageDialog(this, "Please search and load a record first.", "Update Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String name = nameField.getText().trim();
        String crime = crimeField.getText().trim();
        String sentenceStr = sentenceField.getText().trim();
        String gender = genderComboBox.getSelectedItem().toString();
        String nationality = nationalityField.getText().trim();
        String bailStatus = bailStatusField.getText().trim();
        String jailTerm = jailTermField.getText().trim();

        if (name.isEmpty() || crime.isEmpty() || sentenceStr.isEmpty() || nationality.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name, Crime, Sentence (Years), and Nationality are required.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int sentenceYears;
        try {
            sentenceYears = Integer.parseInt(sentenceStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Sentence (Years) must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        currentRecord.setName(name);
        currentRecord.setCrime(crime);
        currentRecord.setSentenceYears(sentenceYears);
        currentRecord.setGender(gender);
        currentRecord.setNationality(nationality);
        currentRecord.setBailStatus(bailStatus);
        currentRecord.setJailTerm(jailTerm);

        service.updateRecord(currentRecord.getId(), currentRecord);
        JOptionPane.showMessageDialog(this, "Record updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void deleteRecord() {
        if (currentRecord == null) {
            JOptionPane.showMessageDialog(this, "Please search and load a record first.", "Delete Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete record " + currentRecord.getRecordId() + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            service.deleteRecord(currentRecord.getId());
            JOptionPane.showMessageDialog(this, "Record deleted successfully.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
        }
    }

    private void clearForm() {
        currentRecord = null;
        searchIdField.setText("");
        nameField.setText("");
        crimeField.setText("");
        sentenceField.setText("");
        genderComboBox.setSelectedIndex(0);
        nationalityField.setText("");
        bailStatusField.setText("");
        jailTermField.setText("");
    }
}