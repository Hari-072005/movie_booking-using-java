import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class MovieBook {
    public static void main(String[] args) {
        // Create the main frame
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
}
