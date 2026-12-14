import javax.swing.*;
import java.awt.*;

public class TaskManager {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Task Manager");
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JLabel titleLabel = new JLabel("MY TASKS");
        JTextField taskField = new JTextField();
        JButton addButton = new JButton("Add Task");
        JButton clearButton = new JButton("Clear All");
        JTextArea taskArea = new JTextArea();
        taskArea.setEditable(false);

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        inputPanel.add(taskField);
        inputPanel.add(addButton);

        JScrollPane scrollPane = new JScrollPane(taskArea);

        bottomPanel.add(clearButton);

        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {

            String task = taskField.getText().trim();

            if (!task.isEmpty()) {
                taskArea.append("- " + task + "\n");
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(
                    frame,
                    "Please enter a task first!"
                );
            }
        });

        clearButton.addActionListener(e -> {
            taskArea.setText("");
        });

        // Display GUI
        frame.add(mainPanel);
        frame.setSize(450, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
