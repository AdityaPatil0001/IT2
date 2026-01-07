package Run;

import java.awt.Image;
import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class App {

  public static void main(String[] args) {
    
    final int WIDTH = 1300; //width of window
    final int HEIGHT = 800; //height of window

    JFrame window = new JFrame("London Underground Navigation System"); 
    //name displayed on top left of window
    window.setSize(WIDTH, HEIGHT); //size of window
    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //exit program when window is closed
    //window.setResizable(true);
    window.setVisible(true); //make window visible

    JLabel label = new JLabel();
    Image img = new ImageIcon("src/GUI/map.png").getImage(); // get image
    //Image map = img.getScaledInstance(WIDTH, HEIGHT,  java.awt.Image.SCALE_SMOOTH);
    
    //new enlarged image
    // scale it the smooth way

    /*DotLabel dotlabel = new DotLabel(new ImageIcon(img));
    dotlabel.addDot(330 - 8,275 - 28); //Bond Street
    dotlabel.addDot(476 - 8,398 - 28); 
    dotlabel.addDot(604 - 8,462 - 28); */

    label.setIcon(new ImageIcon(img)); //set image to label

    window.addMouseListener(new MouseAdapter() {
        @Override //override due to this being an abstract class    
        public void mouseClicked(MouseEvent e) {
            int x = e.getX(); //get x and y coordinates of mouse click
            int y = e.getY();
            System.out.println("X: " + x + " Y: " + y); //print coordinates to console
        }});
      
    window.add(label);
   }
  
}


// package Run;

// import java.awt.*;
// import javax.swing.*;
// import java.awt.event.MouseAdapter;
// import java.awt.event.MouseEvent;

// public class App {

//     public static void main(String[] args) {

//         final int WIDTH = 1300;
//         final int HEIGHT = 800;

//         JFrame window = new JFrame("London Underground Navigation System");
//         window.setSize(WIDTH, HEIGHT);
//         window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         window.setLayout(new BorderLayout());

//         // -----------------------------------
//         // NAVBAR (top)
//         // -----------------------------------
//         JPanel navbar = new JPanel();
//         navbar.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
//         navbar.setBackground(new Color(240, 240, 240));

//         JLabel fromLabel = new JLabel("From:");
//         JTextField fromField = new JTextField(10);
//         JLabel toLabel = new JLabel("To:");
//         JTextField toField = new JTextField(10);
//         JLabel viaLabel = new JLabel("Via:");
//         JTextField viaField = new JTextField(10);
//         JButton goButton = new JButton("Go");

//         navbar.add(fromLabel);
//         navbar.add(fromField);
//         navbar.add(toLabel);
//         navbar.add(toField);
//         navbar.add(viaLabel);
//         navbar.add(viaField);
//         navbar.add(goButton);

//         window.add(navbar, BorderLayout.NORTH);

//         // -----------------------------------
//         // MAIN CONTENT AREA (map + right panel)
//         // -----------------------------------
//         JPanel mainContent = new JPanel(new BorderLayout());

//         // ----- Left: Map panel -----
//         JPanel mapPanel = new JPanel(null) {
//             Image img = new ImageIcon("src/GUI/map.png").getImage();

//             @Override
//             protected void paintComponent(Graphics g) {
//                 super.paintComponent(g);
//                 int mapWidth = (int) (getWidth());  // occupy full width of this panel
//                 int mapHeight = getHeight();
//                 g.drawImage(img, 0, 0, mapWidth, mapHeight, this);
//             }
//         };
//         mapPanel.setPreferredSize(new Dimension((int) (WIDTH * 0.75), HEIGHT));
//         mapPanel.setBackground(Color.WHITE);

//         // Click detection
//         mapPanel.addMouseListener(new MouseAdapter() {
//             @Override
//             public void mouseClicked(MouseEvent e) {
//                 System.out.println("Map Clicked at: X=" + e.getX() + " Y=" + e.getY());
//             }
//         });

//         // ----- Right: Recent journeys panel -----
//         JPanel rightPanel = new JPanel();
//         rightPanel.setPreferredSize(new Dimension((int) (WIDTH * 0.25), HEIGHT));
//         rightPanel.setLayout(new BorderLayout());
//         rightPanel.setBackground(new Color(250, 250, 250));

//         JLabel recentLabel = new JLabel("Recent Journeys");
//         recentLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
//         recentLabel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 0));

//         DefaultListModel<String> journeyModel = new DefaultListModel<>();
//         journeyModel.addElement("Baker Street → Oxford Circus");
//         journeyModel.addElement("King’s Cross → Waterloo");
//         journeyModel.addElement("Liverpool St → Stratford");
//         journeyModel.addElement("Paddington → Victoria");
//         journeyModel.addElement("Canary Wharf → London Bridge");

//         JList<String> journeyList = new JList<>(journeyModel);
//         journeyList.setFont(new Font("SansSerif", Font.PLAIN, 14));
//         journeyList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//         journeyList.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

//         JScrollPane scrollPane = new JScrollPane(journeyList);
//         scrollPane.setBorder(BorderFactory.createEmptyBorder());

//         JButton clearButton = new JButton("Clear History");
//         clearButton.addActionListener(e -> journeyModel.clear());

//         JPanel bottomPanel = new JPanel();
//         bottomPanel.add(clearButton);

//         rightPanel.add(recentLabel, BorderLayout.NORTH);
//         rightPanel.add(scrollPane, BorderLayout.CENTER);
//         rightPanel.add(bottomPanel, BorderLayout.SOUTH);

//         // Add both to main area
//         mainContent.add(mapPanel, BorderLayout.CENTER);
//         mainContent.add(rightPanel, BorderLayout.EAST);

//         window.add(mainContent, BorderLayout.CENTER);

//         window.setVisible(true);
//     }
// }

