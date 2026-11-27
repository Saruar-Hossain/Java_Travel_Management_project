
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class start extends JFrame {

    JTextField searchField;
    JButton searchButton;

    start() {
        createFrame();
        addLabelsAndImages();
        addSearchFunctionality();
        addContactInfo(); 
        setVisible(true);
    }

    public void createFrame() {
        setTitle("Travelling Page");
        setSize(900, 800);
        setLocation(400, 100);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon icon = new ImageIcon("icon.jpeg");
        setIconImage(icon.getImage());

        Container c = getContentPane();
        c.setBackground(Color.black);
        setLayout(null); 
    }

    public void addLabelsAndImages() {
        JLabel label1 = new JLabel("HELLO, TRAVELLERS");
        label1.setForeground(new Color(0, 255, 255));
        label1.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 40));
        label1.setBounds(50, 20, 700, 60);
        add(label1);

        JLabel label2 = new JLabel("Wanna Explore these Places  ----->");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Arial", Font.PLAIN, 20));
        label2.setBounds(50, 80, 700, 30);
        add(label2);

        addImageButton("usa.jpeg", "USA", "Las Vegas", 50, 120);
        addImageButton("paris.jpeg", "France", "Paris", 300, 120);
        addImageButton("italy.jpeg", "Italy", "Rome", 550, 120);
        addImageButton("thailand.jpeg", "Thailand", "Bangkok", 50, 370);
    }

    private void addImageButton(String imagePath, String title, String location, int x, int y) {
        ImageIcon img = new ImageIcon(imagePath);
        JLabel imageLabel = new JLabel(img);
        imageLabel.setBounds(x, y, 200, 200);
        add(imageLabel);

        JButton locationButton = new JButton(title);
        locationButton.setForeground(Color.WHITE);
        locationButton.setBackground(new Color(255, 165, 0));
        locationButton.setBounds(x + 60, y + 210, 120, 30);
        add(locationButton);

        locationButton.addActionListener(new ActionListener() {
          
            public void actionPerformed(ActionEvent e) {
                openNewWindow(location);
            }
        });
    }

    public void addSearchFunctionality() {
        searchField = new JTextField();
        searchField.setBounds(430, 480, 250, 30);
        searchField.setFont(new Font("Arial", Font.PLAIN, 18));
        searchField.setBackground(Color.WHITE);
        searchField.setForeground(Color.BLACK);
        add(searchField);

        searchButton = new JButton("Search");
        searchButton.setBounds(430, 540, 250, 30);
        searchButton.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));
        searchButton.setBackground(new Color(0, 128, 128));
        searchButton.setForeground(Color.WHITE);
        add(searchButton);

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchText = searchField.getText().toLowerCase();

               
                if (searchText.equals("usa")) {
                    openNewWindow("Las Vegas");
                } else if (searchText.equals("thailand")) {
                    openNewWindow("Bangkok");
                } else if (searchText.equals("italy")) {
                    openNewWindow("Rome");
                } else if (searchText.equals("france")) {
                    openNewWindow("Paris");
                } else {
                    
                    showNoPackagesDialog();
                }
            }
        });
    }

    public void addContactInfo() {
      
        JTextField contactInfoField = new JTextField("      Contact Info:+1 (555) 123-4567                                 Email: hasnain@gmail.com");
        contactInfoField.setBounds(0, 650, 900, 20); 
        contactInfoField.setFont(new Font("Arial", Font.PLAIN, 20));
        contactInfoField.setEditable(false);
        contactInfoField.setForeground(Color.BLACK); 
        contactInfoField.setBackground(Color.WHITE); 
        add(contactInfoField);
    }

    public void openNewWindow(String location) {
        JFrame newWindow = new JFrame(location + " Page");
        newWindow.setSize(800, 600);
        newWindow.setLocation(500, 300);
        newWindow.setResizable(false);
        newWindow.setLayout(null);

        JLabel backgroundLabel = new JLabel();
        backgroundLabel.setBounds(0, 0, newWindow.getWidth(), newWindow.getHeight());

        
        if (location.equalsIgnoreCase("Las Vegas")) {
            ImageIcon lasVegasImage = new ImageIcon("las vegas.jpg");
            backgroundLabel.setIcon(new ImageIcon(lasVegasImage.getImage().getScaledInstance(newWindow.getWidth(), newWindow.getHeight(), Image.SCALE_SMOOTH)));
        } else if (location.equalsIgnoreCase("Rome")) {
            ImageIcon romeImage = new ImageIcon("rome2.jpg");
            backgroundLabel.setIcon(new ImageIcon(romeImage.getImage().getScaledInstance(newWindow.getWidth(), newWindow.getHeight(), Image.SCALE_SMOOTH)));
        } else if (location.equalsIgnoreCase("Paris")) {
            ImageIcon parisImage = new ImageIcon("paris2.jpg");
            backgroundLabel.setIcon(new ImageIcon(parisImage.getImage().getScaledInstance(newWindow.getWidth(), newWindow.getHeight(), Image.SCALE_SMOOTH)));
        } else if (location.equalsIgnoreCase("Bangkok")) {
            ImageIcon bangkokImage = new ImageIcon("bangkok2.jpg");
            backgroundLabel.setIcon(new ImageIcon(bangkokImage.getImage().getScaledInstance(newWindow.getWidth(), newWindow.getHeight(), Image.SCALE_SMOOTH)));
        }

        newWindow.setContentPane(new JLabel(backgroundLabel.getIcon()));
        newWindow.getContentPane().setLayout(null); 

        JLabel welcomeLabel = new JLabel("WELCOME TO " + location.toUpperCase());
        welcomeLabel.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 40));
        welcomeLabel.setBounds(50, 20, 600, 40);
        welcomeLabel.setForeground(new Color(0, 255, 255));
        newWindow.getContentPane().add(welcomeLabel);

        JLabel packageLabel = new JLabel("AVAILABLE  PACKAGES:");
        packageLabel.setFont(new Font("Arial", Font.BOLD, 20));
        packageLabel.setBounds(50, 60, 400, 30);
        packageLabel.setForeground(Color.WHITE);
        newWindow.getContentPane().add(packageLabel);

        JTextArea packageDetails = new JTextArea();
        packageDetails.setBounds(50, 120, 700, 300);
        packageDetails.setForeground(Color.WHITE);
        packageDetails.setBackground(new Color(0, 0, 0, 0));  
        packageDetails.setFont(new Font("Arial", Font.PLAIN, 16));
        packageDetails.setEditable(false);
        packageDetails.setLineWrap(true);
        packageDetails.setWrapStyleWord(true);
        newWindow.getContentPane().add(packageDetails);

        
        if (location.equalsIgnoreCase("Las Vegas")) {
            packageDetails.setText("Package 1 ---> Budget Explorer: 3 days, 2 nights at a 3-star hotel, per person, $1,800 total.\n" +
                    "Package 2 ---> Deluxe Experience: 4 days, 3 nights at a 4-star hotel, per person, $3,600 total.\n" +
                    "Package 3 ---> VIP Dream Tour: 5 days, 4 nights at a 5-star resort, per person, $7,200 total.");
        } else if (location.equalsIgnoreCase("Rome")) {
            packageDetails.setText("Package 1 ---> Cultural Escape: 3 days, 2 nights at a 3-star hotel, per person, $1,200 total.\n" +
                    "Package 2 ---> Ancient Wonders: 4 days, 3 nights at a 4-star hotel, per person, $3,200 total.\n" +
                    "Package 3 ---> Luxury Rome: 5 days, 4 nights at a 5-star resort, per person, $6,200 total.");
        } else if (location.equalsIgnoreCase("Paris")) {
            packageDetails.setText("Package 1 ---> Romantic Getaway: 3 days, 2 nights at a 3-star hotel, per person, $1,000 total.\n" +
                    "Package 2 ---> Parisian Dreams: 4 days, 3 nights at a 4-star hotel, per person, $2,500 total.\n" +
                    "Package 3 ---> Luxury in the City of Light: 5 days, 4 nights at a 5-star resort, per person, $5,500 total.");
        } else if (location.equalsIgnoreCase("Bangkok")) {
            packageDetails.setText("Package 1 ---> Thai Adventure: 3 days, 2 nights at a 3-star hotel, per person, $900 total.\n" +
                    "Package 2 ---> Tropical Bliss: 4 days, 3 nights at a 4-star hotel, per person, $2,400 total.\n" +
                    "Package 3 ---> VIP Thailand: 5 days, 4 nights at a 5-star resort, per person, $5,000 total.");
        }

       
        JPanel messagePanel = new JPanel();  
        messagePanel.setBounds(50, 410, 700, 40);  
        messagePanel.setBackground(new Color(0, 0, 0, 180));  
        messagePanel.setOpaque(true);  

        JLabel contactMessage = new JLabel("Choose a package then contact us.");
        contactMessage.setFont(new Font("Verdana", Font.BOLD, 26));  
        contactMessage.setForeground(Color.YELLOW);  
        messagePanel.add(contactMessage);  

        newWindow.getContentPane().add(messagePanel);  

        newWindow.setVisible(true);
    }

    public void showNoPackagesDialog() {
        JFrame errorFrame = new JFrame("Error");
        errorFrame.setSize(450, 250);
        errorFrame.setLocation(600, 400);
        errorFrame.setResizable(false);
        errorFrame.setLayout(null);

       
        JLabel backgroundLabel = new JLabel();
        backgroundLabel.setBounds(0, 0, errorFrame.getWidth(), errorFrame.getHeight());

        ImageIcon errorImage = new ImageIcon("404.jpg");
        backgroundLabel.setIcon(new ImageIcon(errorImage.getImage().getScaledInstance(errorFrame.getWidth(), errorFrame.getHeight(), Image.SCALE_SMOOTH)));

        
        errorFrame.add(backgroundLabel);

        
        JLabel errorMessage = new JLabel("No packages available for this location.");
        errorMessage.setBounds(10, 10, 400, 50);
        errorMessage.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 40));
        errorMessage.setHorizontalAlignment(SwingConstants.CENTER);
        errorMessage.setForeground(Color.white); 
        backgroundLabel.add(errorMessage); 

        errorFrame.setVisible(true);
    }

    public static void main(String[] args) {
        new start();
    }
}
