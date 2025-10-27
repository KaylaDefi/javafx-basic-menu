import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

/**
 * MenuApplication - A simple Swing application with menu-driven functionality
 * Features: Display date/time, save to log file, change background color, and exit
 */
public class MenuApplication extends JFrame {
    
    private JTextArea textArea;
    private Color randomGreenHue;
    private Random random;
    
    public MenuApplication() {
        // Initialize random number generator and green hue
        random = new Random();
        randomGreenHue = generateRandomGreenHue();
        
        // Set up the frame
        setTitle("Menu Application");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create the text area
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        // Add text area to frame
        add(scrollPane, BorderLayout.CENTER);
        
        // Create the menu bar
        createMenuBar();
        
        setVisible(true);
    }
    
    /**
     * Creates the menu bar with four menu options
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");
        
        // Menu Item 1: Display Date and Time
        JMenuItem dateTimeItem = new JMenuItem("Display Date and Time");
        dateTimeItem.addActionListener(e -> displayDateTime());
        menu.add(dateTimeItem);
        
        // Menu Item 2: Save to Log File
        JMenuItem saveLogItem = new JMenuItem("Save to Log File");
        saveLogItem.addActionListener(e -> saveToLogFile());
        menu.add(saveLogItem);
        
        // Menu Item 3: Change Background to Random Green
        JMenuItem changeColorItem = new JMenuItem("Change Background to Green");
        changeColorItem.addActionListener(e -> changeBackgroundColor());
        menu.add(changeColorItem);
        
        // Separator for visual organization
        menu.addSeparator();
        
        // Menu Item 4: Exit Program
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> exitProgram());
        menu.add(exitItem);
        
        menuBar.add(menu);
        setJMenuBar(menuBar);
    }
    
    /**
     * Displays current date and time in the text area
     */
    private void displayDateTime() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);
        
        textArea.append("Current Date and Time: " + formattedDateTime + "\n");
        textArea.setCaretPosition(textArea.getDocument().getLength());
    }
    
    /**
     * Saves the text area contents to log.txt file
     */
    private void saveToLogFile() {
        try (FileWriter writer = new FileWriter("log.txt")) {
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(this, 
                "Content saved to log.txt successfully!", 
                "Save Successful", 
                JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, 
                "Error saving to file: " + e.getMessage(), 
                "Save Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Generates a random green hue color
     * Green colors have high G value (150-255) and lower R and B values
     */
    private Color generateRandomGreenHue() {
        int red = random.nextInt(100);        // Low red: 0-99
        int green = 150 + random.nextInt(106); // High green: 150-255
        int blue = random.nextInt(100);        // Low blue: 0-99
        return new Color(red, green, blue);
    }
    
    /**
     * Changes the frame background to the random green hue
     * Uses the same color for the entire execution
     */
    private void changeBackgroundColor() {
        getContentPane().setBackground(randomGreenHue);
        textArea.setBackground(randomGreenHue);
        
        // Display the RGB values in the text area
        String colorInfo = String.format("Background changed to Green Hue - RGB(%d, %d, %d) - #%02X%02X%02X\n",
            randomGreenHue.getRed(), 
            randomGreenHue.getGreen(), 
            randomGreenHue.getBlue(),
            randomGreenHue.getRed(), 
            randomGreenHue.getGreen(), 
            randomGreenHue.getBlue());
        textArea.append(colorInfo);
        textArea.setCaretPosition(textArea.getDocument().getLength());
    }
    
    /**
     * Exits the program
     */
    private void exitProgram() {
        int choice = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to exit?", 
            "Exit Confirmation", 
            JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
    
    /**
     * Main method to launch the application
     */
    public static void main(String[] args) {
        // Use SwingUtilities to ensure thread safety
        SwingUtilities.invokeLater(() -> new MenuApplication());
    }
}
