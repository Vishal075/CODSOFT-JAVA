import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class StudentGradeCalculator extends JFrame implements ActionListener {

    JTextField sub1, sub2, sub3, sub4, sub5;
    JButton calculateBtn, resetBtn;
    JLabel totalLabel, avgLabel, gradeLabel;

    StudentGradeCalculator() {

        setTitle("Student Grade Calculator");
        setSize(500, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel with custom background
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(58, 123, 213),
                        0, getHeight(), new Color(0, 210, 255));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        panel.setLayout(null);

        Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 15);
        Font resultFont = new Font("Segoe UI", Font.BOLD, 16);

        JLabel title = new JLabel("Student Grade Calculator");
        title.setBounds(90, 20, 350, 30);
        title.setFont(titleFont);
        title.setForeground(Color.WHITE);
        panel.add(title);

        // Subject labels & text fields
        JLabel l1 = new JLabel("Subject 1:");
        l1.setBounds(80, 90, 100, 25);
        l1.setFont(labelFont);
        l1.setForeground(Color.WHITE);
        panel.add(l1);

        sub1 = new JTextField();
        sub1.setBounds(200, 90, 150, 25);
        panel.add(sub1);

        JLabel l2 = new JLabel("Subject 2:");
        l2.setBounds(80, 130, 100, 25);
        l2.setFont(labelFont);
        l2.setForeground(Color.WHITE);
        panel.add(l2);

        sub2 = new JTextField();
        sub2.setBounds(200, 130, 150, 25);
        panel.add(sub2);

        JLabel l3 = new JLabel("Subject 3:");
        l3.setBounds(80, 170, 100, 25);
        l3.setFont(labelFont);
        l3.setForeground(Color.WHITE);
        panel.add(l3);

        sub3 = new JTextField();
        sub3.setBounds(200, 170, 150, 25);
        panel.add(sub3);

        JLabel l4 = new JLabel("Subject 4:");
        l4.setBounds(80, 210, 100, 25);
        l4.setFont(labelFont);
        l4.setForeground(Color.WHITE);
        panel.add(l4);

        sub4 = new JTextField();
        sub4.setBounds(200, 210, 150, 25);
        panel.add(sub4);

        JLabel l5 = new JLabel("Subject 5:");
        l5.setBounds(80, 250, 100, 25);
        l5.setFont(labelFont);
        l5.setForeground(Color.WHITE);
        panel.add(l5);

        sub5 = new JTextField();
        sub5.setBounds(200, 250, 150, 25);
        panel.add(sub5);

        // Buttons
        calculateBtn = new JButton("Calculate");
        calculateBtn.setBounds(120, 310, 110, 35);
        calculateBtn.setBackground(new Color(46, 204, 113));
        calculateBtn.setForeground(Color.WHITE);
        calculateBtn.addActionListener(this);
        panel.add(calculateBtn);

        resetBtn = new JButton("Reset");
        resetBtn.setBounds(250, 310, 100, 35);
        resetBtn.setBackground(new Color(231, 76, 60));
        resetBtn.setForeground(Color.WHITE);
        resetBtn.addActionListener(this);
        panel.add(resetBtn);

        // Result labels
        totalLabel = new JLabel("Total Marks: ");
        totalLabel.setBounds(80, 370, 300, 25);
        totalLabel.setFont(resultFont);
        totalLabel.setForeground(Color.WHITE);
        panel.add(totalLabel);

        avgLabel = new JLabel("Average Percentage: ");
        avgLabel.setBounds(80, 405, 300, 25);
        avgLabel.setFont(resultFont);
        avgLabel.setForeground(Color.WHITE);
        panel.add(avgLabel);

        gradeLabel = new JLabel("Grade: ");
        gradeLabel.setBounds(80, 440, 300, 25);
        gradeLabel.setFont(resultFont);
        gradeLabel.setForeground(Color.WHITE);
        panel.add(gradeLabel);

        add(panel);
        setVisible(true);
    }

    // Button actions
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == calculateBtn) {

            try {
                int m1 = Integer.parseInt(sub1.getText());
                int m2 = Integer.parseInt(sub2.getText());
                int m3 = Integer.parseInt(sub3.getText());
                int m4 = Integer.parseInt(sub4.getText());
                int m5 = Integer.parseInt(sub5.getText());

                if (m1 > 100 || m2 > 100 || m3 > 100 || m4 > 100 || m5 > 100) {
                    JOptionPane.showMessageDialog(this, "Marks should be between 0 and 100");
                    return;
                }

                int total = m1 + m2 + m3 + m4 + m5;
                double average = total / 5.0;

                String grade;
                if (average >= 90) {
                    grade = "A+";
                } else if (average >= 80) {
                    grade = "A";
                } else if (average >= 70) {
                    grade = "B";
                } else if (average >= 60) {
                    grade = "C";
                } else if (average >= 40) {
                    grade = "D";
                } else {
                    grade = "Fail";
                }

                totalLabel.setText("Total Marks: " + total);
                avgLabel.setText("Average Percentage: " + String.format("%.2f", average) + "%");
                gradeLabel.setText("Grade: " + grade);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid marks");
            }
        }

        if (e.getSource() == resetBtn) {
            sub1.setText("");
            sub2.setText("");
            sub3.setText("");
            sub4.setText("");
            sub5.setText("");
            totalLabel.setText("Total Marks: ");
            avgLabel.setText("Average Percentage: ");
            gradeLabel.setText("Grade: ");
        }
    }

    public static void main(String[] args) {
        new StudentGradeCalculator();
    }
}
