import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MovieBookingApp extends JFrame {

    private CardLayout cardLayout;
    private JPanel cardsPanel;

    // Login Page components
    private JPanel loginPanel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, switchToRegisterButton;

    // Register Page components
    private JPanel registerPanel;
    private JTextField newUsernameField;
    private JPasswordField newPasswordField;
    private JButton registerButton, switchToLoginButton;

    // Movie Booking Page components
    private JPanel bookingPanel;
    private JComboBox<String> movieComboBox;
    private JComboBox<String> theaterComboBox;
    private JSpinner ticketSpinner;
    private JButton bookButton, logoutButton;
    private JLabel welcomeLabel;

    // Logged-in user information
    private String loggedInUser = "";

    // Database connection settings
    private static final String URL = "jdbc:mysql://localhost:3306/moviebookingapp";  // Change to your database URL
    private static final String DB_USER = "hari";  // Change to your database username
    private static final String DB_PASSWORD = "1983";  // Change to your database password

    public MovieBookingApp() {
        setTitle("Movie Booking System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cardsPanel = new JPanel(cardLayout);

        createLoginPage();
        createRegisterPage();
        createMovieBookingPage();

        cardsPanel.add(loginPanel, "LoginPage");
        cardsPanel.add(registerPanel, "RegisterPage");
        cardsPanel.add(bookingPanel, "BookingPage");

        cardLayout.show(cardsPanel, "LoginPage");

        add(cardsPanel);
        setVisible(true);
    }

    // Create Login Page
    private void createLoginPage() {
        loginPanel = new JPanel();
        loginPanel.setLayout(new GridLayout(4, 1));
        loginPanel.setBackground(new Color(30, 30, 30)); // Dark background for the login panel
        JLabel label=new JLabel("UserName:");
        loginPanel.add(label);
        label.setForeground(Color.PINK);
        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(90, 30));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        loginPanel.add(usernameField);
        JLabel l2=new JLabel("Password");
        loginPanel.add(l2);
        l2.setForeground(Color.PINK);
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(90, 30));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        loginPanel.add(passwordField);

        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(70, 130, 180)); // SteelBlue color for the button
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.addActionListener(e -> handleLogin());
        loginPanel.add(loginButton);

        switchToRegisterButton = new JButton("Register");
        switchToRegisterButton.setBackground(new Color(50, 205, 50)); // LimeGreen color for the button
        switchToRegisterButton.setForeground(Color.WHITE);
        switchToRegisterButton.setFont(new Font("Arial", Font.BOLD, 14));
        switchToRegisterButton.addActionListener(e -> cardLayout.show(cardsPanel, "RegisterPage"));
        loginPanel.add(switchToRegisterButton);
    }

    // Create Register Page
    private void createRegisterPage() {
        registerPanel = new JPanel();
        registerPanel.setLayout(new GridLayout(4, 1));
        registerPanel.setBackground(new Color(30, 30, 30));

        registerPanel.add(new JLabel("New Username:"));
        newUsernameField = new JTextField();
        newUsernameField.setPreferredSize(new Dimension(200, 30));
        newUsernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        newUsernameField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        registerPanel.add(newUsernameField);

        registerPanel.add(new JLabel("New Password:"));
        newPasswordField = new JPasswordField();
        newPasswordField.setPreferredSize(new Dimension(200, 30));
        newPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));
        newPasswordField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        registerPanel.add(newPasswordField);

        registerButton = new JButton("Register");
        registerButton.setBackground(new Color(70, 130, 180));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.addActionListener(e -> handleRegister());
        registerPanel.add(registerButton);

        switchToLoginButton = new JButton("Back to Login");
        switchToLoginButton.setBackground(new Color(220, 20, 60)); // Crimson color for the button
        switchToLoginButton.setForeground(Color.WHITE);
        switchToLoginButton.setFont(new Font("Arial", Font.BOLD, 14));
        switchToLoginButton.addActionListener(e -> cardLayout.show(cardsPanel, "LoginPage"));
        registerPanel.add(switchToLoginButton);
    }

    // Create Movie Booking Page
    private void createMovieBookingPage() {
        bookingPanel = new JPanel();
        bookingPanel.setLayout(new BorderLayout());
        bookingPanel.setBackground(new Color(255, 255, 255)); // White background for the booking page

        welcomeLabel = new JLabel("Welcome to Movie Booking", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setForeground(new Color(70, 130, 180)); // SteelBlue color for the label
        bookingPanel.add(welcomeLabel, BorderLayout.NORTH);

        String[] movies = {"Select Movie", "Avatar 2", "Spider-Man: No Way Home", "Black Panther: Wakanda Forever"};
        movieComboBox = new JComboBox<>(movies);
        movieComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        movieComboBox.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        bookingPanel.add(movieComboBox, BorderLayout.CENTER);

        String[] theaters = {"Select Theater", "PVP", "Cine Prime", "Siva Cinemas"};
        theaterComboBox = new JComboBox<>(theaters);
        theaterComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        theaterComboBox.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        bookingPanel.add(theaterComboBox, BorderLayout.LINE_START);

        ticketSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        bookingPanel.add(ticketSpinner, BorderLayout.PAGE_START);

        bookButton = new JButton("Book Tickets");
        bookButton.setBackground(new Color(70, 130, 180));
        bookButton.setForeground(Color.WHITE);
        bookButton.setFont(new Font("Arial", Font.BOLD, 14));
        bookButton.addActionListener(e -> handleBooking());
        bookingPanel.add(bookButton, BorderLayout.LINE_END);

        logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(220, 20, 60)); // Crimson color
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.addActionListener(e -> handleLogout());
        bookingPanel.add(logoutButton, BorderLayout.SOUTH);
    }

    // Handle Login
    private void handleLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        try (Connection conn = DatabaseConnection.connect()) {
            String query = "SELECT * FROM users WHERE username = ? AND password = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, username);
                stmt.setString(2, password);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    loggedInUser = username;
                    cardLayout.show(cardsPanel, "BookingPage");
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials! Please try again.");
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error connecting to database.");
            e.printStackTrace();
        }
    }

    // Handle Register
    private void handleRegister() {
        String newUsername = newUsernameField.getText();
        String newPassword = new String(newPasswordField.getPassword());

        try (Connection conn = DatabaseConnection.connect()) {
            String checkUserQuery = "SELECT * FROM users WHERE username = ?";
            try (PreparedStatement stmt = conn.prepareStatement(checkUserQuery)) {
                stmt.setString(1, newUsername);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Username already exists! Please choose a different username.");
                } else {
                    String insertQuery = "INSERT INTO users (username, password) VALUES (?, ?)";
                    try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                        insertStmt.setString(1, newUsername);
                        insertStmt.setString(2, newPassword);
                        insertStmt.executeUpdate();
                        JOptionPane.showMessageDialog(this, "Registration successful! You can now log in.");
                        cardLayout.show(cardsPanel, "LoginPage");
                    }
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error connecting to database.");
            e.printStackTrace();
        }
    }

    // Handle Movie Booking
    private void handleBooking() {
        String selectedMovie = (String) movieComboBox.getSelectedItem();
        String selectedTheater = (String) theaterComboBox.getSelectedItem();
        int ticketCount = (int) ticketSpinner.getValue();

        if ("Select Movie".equals(selectedMovie) || "Select Theater".equals(selectedTheater)) {
            JOptionPane.showMessageDialog(this, "Please select both a movie and a theater!");
            return;
        }

        try (Connection conn = DatabaseConnection.connect()) {
            String query = "INSERT INTO users_bookings (username, movie, theater, tickets) VALUES (?, ?, ?, ?)";

            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, loggedInUser);
                stmt.setString(2, selectedMovie);
                stmt.setString(3, selectedTheater);
                stmt.setInt(4, ticketCount);

                int rowsAffected = stmt.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Booking Confirmed!\n" +
                            "Movie: " + selectedMovie + "\n" +
                            "Tickets: " + ticketCount + "\n" +
                            "Theater: " + selectedTheater + "\n" +
                            "User: " + loggedInUser);
                } else {
                    JOptionPane.showMessageDialog(this, "Booking failed, please try again.");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error booking tickets: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error connecting to the database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Handle Logout
    private void handleLogout() {
        loggedInUser = "";
        cardLayout.show(cardsPanel, "LoginPage");
    }

    public static void main(String[] args) {
        new MovieBookingApp();
    }
}
