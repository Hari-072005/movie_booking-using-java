import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TheaterShowtimeDateSelectionApp {
    public static void main(String[] args) {
        // Create the frame
        JFrame frame = new JFrame("Theater, Showtime & Date Selection");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLayout(new BorderLayout());

        // Title label
        JLabel titleLabel = new JLabel("Select Theater, Date, and Showtime", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        frame.add(titleLabel, BorderLayout.NORTH);

        // Main panel for selections
        JPanel selectionPanel = new JPanel();
        selectionPanel.setLayout(new GridLayout(3, 2, 10, 10));

        // Theater selection
        JLabel theaterLabel = new JLabel("Select Theater: ");
        theaterLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        JComboBox<String> theaterComboBox = new JComboBox<>(new String[]{
                "Theater 1", "Theater 2", "Theater 3", "Theater 4"
        });

        // Date selection
        JLabel dateLabel = new JLabel("Select Date: ");
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        JComboBox<String> dateComboBox = new JComboBox<>(new String[]{
                "2024-11-19", "2024-11-20", "2024-11-21", "2024-11-22"
        });

        // Showtime selection
        JLabel showtimeLabel = new JLabel("Select Showtime: ");
        showtimeLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        JComboBox<String> showtimeComboBox = new JComboBox<>(new String[]{
                "10:00 AM", "1:00 PM", "4:00 PM", "7:00 PM", "10:00 PM"
        });

        // Add components to selection panel
        selectionPanel.add(theaterLabel);
        selectionPanel.add(theaterComboBox);
        selectionPanel.add(dateLabel);
        selectionPanel.add(dateComboBox);
        selectionPanel.add(showtimeLabel);
        selectionPanel.add(showtimeComboBox);
        frame.add(selectionPanel, BorderLayout.CENTER);

        // Panel for action buttons
        JPanel buttonPanel = new JPanel();
        JButton confirmButton = new JButton("Confirm");
        JButton cancelButton = new JButton("Cancel");
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Confirm button action listener
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String theater = (String) theaterComboBox.getSelectedItem();
                String date = (String) dateComboBox.getSelectedItem();
                String showtime = (String) showtimeComboBox.getSelectedItem();

                JOptionPane.showMessageDialog(frame,
                        "You selected:\nTheater: " + theater + "\nDate: " + date + "\nShowtime: " + showtime,
                        "Selection Confirmed",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Cancel button action listener
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                theaterComboBox.setSelectedIndex(0);
                dateComboBox.setSelectedIndex(0);
                showtimeComboBox.setSelectedIndex(0);
            }
        });

        // Display the frame
        frame.setVisible(true);
    }
}
