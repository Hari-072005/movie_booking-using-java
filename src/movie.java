import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class movie {

    private CardLayout cardLayout;
    private JPanel cardsPanel;
    JFrame f1 =new JFrame();
    public movie() {
        f1.setTitle("Movie Booking System");
        f1.setSize(500, 400);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cardsPanel = new JPanel(cardLayout);

        login();
        moviebook();
        theater();
        seat();

       // cardsPanel.add(login(),"LoginPage");
       // cardsPanel.add(moviebook(),"bookingpage");
        //cardsPanel.add(theater(),"theaterpage");
        //cardsPanel.add(seat(),"seatpage");

        cardLayout.show(cardsPanel, "LoginPage");

        f1.add(cardsPanel);
        f1.setVisible(true);
    }
    void login(){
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
    void moviebook(){
        JFrame frame = new JFrame("Movie Booking");

        // Load images
        ImageIcon image1 = new ImageIcon("C:\\Users\\Admin\\IdeaProjects\\ticket booking\\src\\a.png");
        ImageIcon image2 = new ImageIcon("C:\\Users\\Admin\\IdeaProjects\\ticket booking\\src\\b.png");
        ImageIcon image3 = new ImageIcon("C:\\Users\\Admin\\IdeaProjects\\ticket booking\\src\\h.png");
        ImageIcon image4 = new ImageIcon("C:\\Users\\Admin\\IdeaProjects\\ticket booking\\src\\c.png");
        ImageIcon image5 = new ImageIcon("C:\\Users\\Admin\\IdeaProjects\\ticket booking\\src\\ar.png");
        ImageIcon image6 = new ImageIcon("C:\\Users\\Admin\\IdeaProjects\\ticket booking\\src\\dw.png");
        ImageIcon image7 = new ImageIcon("C:\\Users\\Admin\\IdeaProjects\\ticket booking\\src\\m.png");

        // Create labels for each movie with resized dimensions
        JLabel label1 = createLabel("KALKI:2898AD", resizeImage(image1, 202, 250));
        JLabel label2 = createLabel("HANUMAN", resizeImage(image3, 202, 250));
        JLabel label3 = createLabel("ANIMAL", resizeImage(image4, 202, 250));
        JLabel label4 = createLabel("ARJUN REDDY", resizeImage(image5, 202, 250));
        JLabel label5 = createLabel("DEADPOOL & WOLVERINE", resizeImage(image6, 202, 250));
        JLabel label6 = createLabel("MATHU VADALARA 2", resizeImage(image7, 202, 250));

        // Add mouse listeners to each label
        addMouseListenerToLabel(label1, "Continue to book seats for KALKI:2898AD");
        addMouseListenerToLabel(label2, "Continue to book seats for HANUMAN");
        addMouseListenerToLabel(label3, "Continue to book seats for ANIMAL");
        addMouseListenerToLabel(label4, "Continue to book seats for ARJUN REDDY");
        addMouseListenerToLabel(label5, "Continue to book seats for DEADPOOL & WOLVERINE");
        addMouseListenerToLabel(label6, "Continue to book seats for MATHU VADALARA 2");

        // Create a panel with GridLayout for 2 rows and 3 columns
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 3, 10, 10)); // 2 rows, 3 columns, with gaps

        // Add all labels to the panel
        panel.add(label1);
        panel.add(label2);
        panel.add(label3);
        panel.add(label4);
        panel.add(label5);
        panel.add(label6);

        // Set up the frame
        frame.add(panel);
        Image iconImage = image2.getImage(); // Set frame icon
        frame.setIconImage(iconImage);
        frame.setSize(1000, 700); // Adjust frame size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // Helper method to create JLabels with text and image
    private static JLabel createLabel(String text, ImageIcon icon) {
        JLabel label = new JLabel();
        label.setText(text);
        label.setIcon(icon);
        label.setVerticalTextPosition(SwingConstants.BOTTOM);
        label.setHorizontalTextPosition(SwingConstants.CENTER);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(300, 300)); // Set label size
        return label;
    }

    // Helper method to resize the image
    private static ImageIcon resizeImage(ImageIcon icon, int width, int height) {
        if (icon == null) {
            return null;
        }
        Image image = icon.getImage();
        Image resizedImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(resizedImage);
    }

    // Helper method to add MouseListener to a label
    private static void addMouseListenerToLabel(JLabel label, String message) {
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(null, message, "MOVIE SELECTED IS SUCCESSFUL", JOptionPane.INFORMATION_MESSAGE);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                label.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Change cursor to hand when hovering
            }
        });
    }
    void theater(){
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

    }
    void seat(){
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
    }
    public static void main(String args[]){
        new movie();
    }
}
