import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CGPACalculator extends JFrame implements ActionListener {
    private JTextField subjectField;
    private JComboBox<String> gradeBox;
    private JComboBox<Integer> creditBox;
    private JButton addButton, calcButton, clearButton;
    private JTextArea subjectListArea;
    private JTextArea resultArea;

    private ArrayList<Integer> gradePoints = new ArrayList<>();
    private ArrayList<Integer> creditPoints = new ArrayList<>();
    private ArrayList<String> subjectNames = new ArrayList<>();

    public CGPACalculator() {
        setTitle("CGPA Calculator");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(230, 240, 250)); 

    
        JLabel header = new JLabel("CGPA Calculator", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.setForeground(new Color(30, 60, 90));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(245, 250, 255));
        inputPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 140, 200), 2),
            "Add Course",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 16),
            new Color(40, 70, 120)
        ));
        inputPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel subjectLabel = new JLabel("Subject Name:");
        subjectLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JLabel gradeLabel = new JLabel("Grade:");
        gradeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JLabel creditLabel = new JLabel("Credits:");
        creditLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        subjectField = new JTextField(15);
        gradeBox = new JComboBox<>(new String[]{"A+", "A", "B", "C", "D", "F"});
        creditBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});

        addButton = new JButton("Add Subject");
        addButton.setBackground(new Color(60, 120, 200));
        addButton.setForeground(Color.white);
        addButton.setFocusPainted(false);

        clearButton = new JButton("Clear All");
        clearButton.setBackground(new Color(180, 30, 30));
        clearButton.setForeground(Color.white);
        clearButton.setFocusPainted(false);

        calcButton = new JButton("Calculate CGPA");
        calcButton.setBackground(new Color(30, 150, 70));
        calcButton.setForeground(Color.white);
        calcButton.setFocusPainted(false);

        
        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.LINE_END;
        inputPanel.add(subjectLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        inputPanel.add(subjectField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.LINE_END;
        inputPanel.add(gradeLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        inputPanel.add(gradeBox, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.LINE_END;
        inputPanel.add(creditLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        inputPanel.add(creditBox, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(new Color(245, 250, 255));
        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(calcButton);
        inputPanel.add(buttonPanel, gbc);

        add(inputPanel, BorderLayout.WEST);

        
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 140, 200), 2),
            "Subjects Added",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 16),
            new Color(40, 70, 120)
        ));
        listPanel.setBackground(new Color(245, 250, 255));
        listPanel.setPreferredSize(new Dimension(350, 0));  // reduce width a bit

        subjectListArea = new JTextArea();
        subjectListArea.setEditable(false);
        subjectListArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        subjectListArea.setBackground(new Color(230, 240, 255));
        subjectListArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollSubjects = new JScrollPane(subjectListArea);
        listPanel.add(scrollSubjects, BorderLayout.CENTER);

        add(listPanel, BorderLayout.CENTER);

        
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setPreferredSize(new Dimension(180, 0));  // smaller width
        resultPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 140, 200), 2),
            "CGPA Result",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 16),
            new Color(40, 70, 120)
        ));
        resultPanel.setBackground(new Color(245, 250, 255));

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Segoe UI", Font.BOLD, 24));
        resultArea.setForeground(new Color(30, 90, 160));
        resultArea.setBackground(new Color(230, 240, 255));
        resultArea.setMargin(new Insets(30, 10, 10, 10));
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);

        resultPanel.add(resultArea, BorderLayout.CENTER);
        add(resultPanel, BorderLayout.EAST);

        
        addButton.addActionListener(this);
        clearButton.addActionListener(this);
        calcButton.addActionListener(this);

        setVisible(true);
    }

    private int gradeToPoint(String grade) {
        return switch (grade) {
            case "A+" -> 10;
            case "A" -> 9;
            case "B" -> 8;
            case "C" -> 7;
            case "D" -> 6;
            default -> 0;  
        };
    }

    private void updateSubjectList() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-20s %-8s %-14s %-8s\n", "Subject", "Grade", "Grade Points", "Credits"));
        sb.append("---------------------------------------------------------\n");
        for (int i = 0; i < subjectNames.size(); i++) {
            String grade = "";
            switch (gradePoints.get(i)) {
                case 10 -> grade = "A+";
                case 9 -> grade = "A";
                case 8 -> grade = "B";
                case 7 -> grade = "C";
                case 6 -> grade = "D";
                case 0 -> grade = "F";
            }
            sb.append(String.format("%-20s %-8s %-14d %-8d\n", subjectNames.get(i), grade, gradePoints.get(i), creditPoints.get(i)));
        }
        subjectListArea.setText(sb.toString());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String subject = subjectField.getText().trim();
            if (subject.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter the subject name.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String grade = (String) gradeBox.getSelectedItem();
            int credit = (int) creditBox.getSelectedItem();

            int gp = gradeToPoint(grade);

            
            subjectNames.add(subject);
            gradePoints.add(gp);
            creditPoints.add(credit);

        
            updateSubjectList();

    
            subjectField.setText("");
        }

        if (e.getSource() == clearButton) {
            subjectField.setText("");
            subjectNames.clear();
            gradePoints.clear();
            creditPoints.clear();
            subjectListArea.setText("");
            resultArea.setText("");
        }

        if (e.getSource() == calcButton) {
            if (subjectNames.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No subjects added. Please add subjects first.", "Calculation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int totalCredits = 0;
            int weightedSum = 0;
            for (int i = 0; i < gradePoints.size(); i++) {
                weightedSum += gradePoints.get(i) * creditPoints.get(i);
                totalCredits += creditPoints.get(i);
            }
            double gpa = (double) weightedSum / totalCredits;
            resultArea.setText(String.format("Your CGPA is: %.2f", gpa));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CGPACalculator::new);
    }
}