import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SeatSelection{
    public static void main(String[] args) {
        // Create the frame
        JFrame frame = new JFrame("Movie Seat Selection");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new BorderLayout());

        // Title label
        JLabel titleLabel = new JLabel("Select Your Seats", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        frame.add(titleLabel, BorderLayout.NORTH);

        // Seat selection panel
        JPanel seatPanel = new JPanel();
        seatPanel.setLayout(new GridLayout(5, 5, 10, 10)); // 5x5 grid for seats

        // Array to hold checkboxes for seats
        ArrayList<JCheckBox> seatCheckboxes = new ArrayList<>();

        // Add checkboxes for seats
        for (int i = 1; i <= 25; i++) { // Example: 25 seats in total
            JCheckBox seat = new JCheckBox("Seat " + i);
            seatPanel.add(seat);
            seatCheckboxes.add(seat);
        }
        frame.add(seatPanel, BorderLayout.CENTER);

        // Panel for action buttons
        JPanel buttonPanel = new JPanel();
        JButton confirmButton = new JButton("Confirm");
        JButton resetButton = new JButton("Reset");
        buttonPanel.add(confirmButton);
        buttonPanel.add(resetButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Confirm button action listener
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuilder selectedSeats = new StringBuilder("Selected Seats: ");
                boolean hasSelection = false;

                for (JCheckBox seat : seatCheckboxes) {
                    if (seat.isSelected()) {
                        selectedSeats.append(seat.getText()).append(", ");
                        hasSelection = true;
                    }
                }

                if (hasSelection) {
                    // Remove trailing comma and space
                    selectedSeats.setLength(selectedSeats.length() - 2);
                    JOptionPane.showMessageDialog(frame, selectedSeats.toString());
                } else {
                    JOptionPane.showMessageDialog(frame, "No seats selected.");
                }
            }
        });

        // Reset button action listener
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                for (JCheckBox seat : seatCheckboxes) {
                    seat.setSelected(false);
                }
            }
        });

        // Display the frame
        frame.setVisible(true);
    }
}
