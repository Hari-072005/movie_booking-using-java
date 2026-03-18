import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class login {
    public static void main(String[] args) {
        // Create the main frame
        JFrame f1 = new JFrame("LOGIN PAGE");
        f1.setSize(400, 300);
        f1.setLayout(null); // Use absolute layout
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create components
        JLabel l1 = new JLabel("USER NAME:");
        JLabel l2 = new JLabel("PASSWORD:");
        JTextField t1 = new JTextField("Enter User Name");
        JPasswordField p1 = new JPasswordField("Enter Password");
        JButton b1 = new JButton("LOGIN");
        JButton b2 = new JButton("REGISTER");

        // Set bounds for components
        l1.setBounds(50, 50, 100, 30);
        t1.setBounds(160, 50, 150, 30);
        l2.setBounds(50, 100, 100, 30);
        p1.setBounds(160, 100, 150, 30);
        b1.setBounds(50, 160, 100, 30);
        b2.setBounds(160, 160, 150, 30);

        t1.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t1.getText().equals("Enter User Name")) {
                    t1.setText("");
                    t1.setBackground(Color.WHITE); // Reset background on focus
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (t1.getText().isEmpty()) {
                    t1.setBackground(Color.RED); // Highlight red if empty
                    t1.setText("Enter User Name");
                } else {
                    t1.setBackground(Color.WHITE); // Reset if not empty
                }
            }
        });
        // Add focus listeners to validate input and change background color

        p1.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (new String(p1.getPassword()).equals("Enter Password")) {
                    p1.setText("");
                    p1.setBackground(Color.WHITE); // Reset background on focus
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (new String(p1.getPassword()).isEmpty()) {
                    p1.setBackground(Color.RED); // Highlight red if empty
                    p1.setText("Enter Password");
                } else {
                    p1.setBackground(Color.WHITE); // Reset if not empty
                }
            }
        });

        // Add components to the frame
        f1.add(l1);
        f1.add(t1);
        f1.add(l2);
        f1.add(p1);
        f1.add(b1);
        f1.add(b2);

        // Make frame visible
        f1.setVisible(true);
    }
}
