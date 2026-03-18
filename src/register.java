import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class register {
    public static void main(String[] args) {
        JFrame f1 = new JFrame("LOGIN PAGE");
        f1.setSize(400, 400);  // Increased size for Register form
        f1.setLayout(null); // Use absolute layout
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create components for Login Form
        JLabel l1 = new JLabel("USER NAME:");
        JLabel l2 = new JLabel("PASSWORD:");
        JTextField t1 = new JTextField("Enter User Name");
        JPasswordField p1 = new JPasswordField("Enter Password");
        JButton b1 = new JButton("LOGIN");
        JButton b2 = new JButton("REGISTER");

        // Set bounds for login form components
        l1.setBounds(50, 50, 100, 30);
        t1.setBounds(160, 50, 150, 30);
        l2.setBounds(50, 100, 100, 30);
        p1.setBounds(160, 100, 150, 30);
        b1.setBounds(50, 160, 100, 30);
        b2.setBounds(160, 160, 150, 30);

        // Create components for Register Form
        JLabel r1 = new JLabel("USER NAME:");
        JLabel r2 = new JLabel("EMAIL:");
        JLabel r3 = new JLabel("PASSWORD:");
        JLabel r4 = new JLabel("CONFIRM PASSWORD:");
        JTextField r1Text = new JTextField("Enter User Name");
        JTextField r2Text = new JTextField("Enter Email");
        JPasswordField r3Pass = new JPasswordField("Enter Password");
        JPasswordField r4Pass = new JPasswordField("Confirm Password");
        JButton registerButton = new JButton("REGISTER");
        JButton backButton = new JButton("BACK TO LOGIN");
        JLabel errorLabel = new JLabel();

        // Set bounds for register form components
        r1.setBounds(50, 50, 100, 30);
        r1Text.setBounds(160, 50, 150, 30);
        r2.setBounds(50, 100, 100, 30);
        r2Text.setBounds(160, 100, 150, 30);
        r3.setBounds(50, 150, 100, 30);
        r3Pass.setBounds(160, 150, 150, 30);
        r4.setBounds(50, 200, 150, 30);
        r4Pass.setBounds(160, 200, 150, 30);
        registerButton.setBounds(50, 250, 100, 30);
        backButton.setBounds(160, 250, 150, 30);
        errorLabel.setBounds(50, 300, 300, 30);
        errorLabel.setForeground(Color.RED);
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
        // Add focus listeners to clear placeholder text for the register form
        addFocusListeners(r1Text, "Enter User Name");
        addFocusListeners(r2Text, "Enter Email");
        addFocusListeners(r3Pass, "Enter Password");
        addFocusListeners(r4Pass, "Confirm Password");

        // Add ActionListener to Register Button
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = r1Text.getText();
                String email = r2Text.getText();
                String password = new String(r3Pass.getPassword());
                String confirmPassword = new String(r4Pass.getPassword());

                // Validate the registration form
                if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                    errorLabel.setText("All fields must be filled.");
                } else if (!password.equals(confirmPassword)) {
                    errorLabel.setText("Passwords do not match.");
                } else {
                    errorLabel.setText("Registration successful!");
                    // You can add the code to store the user credentials here
                }
            }
        });

        // Add ActionListener to Back to Login Button
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                f1.getContentPane().removeAll();  // Remove all components
                f1.repaint();  // Repaint to reflect changes

                // Add login form components again
                f1.add(l1);
                f1.add(t1);
                f1.add(l2);
                f1.add(p1);
                f1.add(b1);
                f1.add(b2);
                f1.setSize(400, 300);
                f1.setLayout(null);
                f1.revalidate();
                f1.repaint();
            }
        });

        // Add ActionListener to Login Button
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Add logic for login functionality here
            }
        });

        // Add ActionListener to Register Button (to switch to register form)
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                f1.getContentPane().removeAll();  // Remove all components
                f1.repaint();  // Repaint to reflect changes

                // Add register form components
                f1.add(r1);
                f1.add(r1Text);
                f1.add(r2);
                f1.add(r2Text);
                f1.add(r3);
                f1.add(r3Pass);
                f1.add(r4);
                f1.add(r4Pass);
                f1.add(registerButton);
                f1.add(backButton);
                f1.add(errorLabel);
                f1.setSize(400, 400);  // Update the size for register form
                f1.setLayout(null);
                f1.revalidate();
                f1.repaint();
            }
        });

        // Add action listener to the JTextField for Enter key press
        t1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // When Enter is pressed, move focus to password field or trigger login
                p1.requestFocus();
            }
        });

        // Add components to the frame (Login form)
        f1.add(l1);
        f1.add(t1);
        f1.add(l2);
        f1.add(p1);
        f1.add(b1);
        f1.add(b2);

        // Make frame visible
        f1.setVisible(true);
    }

    // Helper method to add focus listeners for clearing placeholder text
    private static void addFocusListeners(JTextField field, String placeholderText) {
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholderText)) {
                    field.setText("");
                    field.setBackground(Color.WHITE); // Reset background on focus
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholderText);
                    field.setBackground(Color.RED); // Highlight red if empty
                } else {
                    field.setBackground(Color.WHITE); // Reset if not empty
                }
            }
        });
    }

    // Helper method to add focus listeners for clearing placeholder text on password fields
    private static void addFocusListeners(JPasswordField field, String placeholderText) {
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (new String(field.getPassword()).equals(placeholderText)) {
                    field.setText("");
                    field.setBackground(Color.WHITE); // Reset background on focus
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (new String(field.getPassword()).isEmpty()) {
                    field.setText(placeholderText);
                    field.setBackground(Color.RED); // Highlight red if empty
                } else {
                    field.setBackground(Color.WHITE); // Reset if not empty
                }
            }
        });
    }
}
