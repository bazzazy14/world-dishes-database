package Project2;

import java.awt.Image;
import java.awt.Toolkit;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * Class        CountryDetails.java
 * Description  A class representing the Details form used by the DishesGUI.
 * Project      World Dishes Database
 * Platform     PC, macOS, jdk 22, NetBeans IDE 18
 * Course       CS 143, EdC
 * Hours       
 * Date         1/26/2025
 * History log  
 * @author      <i>Abigail Galung</i>
 * @version     %1% %0%
 * @see         javax.swing.JDialog
 ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~**/
public class CountryDetails extends javax.swing.JDialog 
{
   //private final Country name;
    private Country country;
    private JLabel photoLabel;
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * Constructor  CountryDetails() 
     * Description  Create an instance of the GUI form, set the default JButton
     *              to be closeJButton and center form.
     * Date         1/26/2025
     * History log  
     * @param       parent DishesGUI
     * @param       country Country
     * @author      <i>Abigail Galung</i>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~**/
// Constructor for CountryDetails that takes DishesGUI and a Country
    public CountryDetails(WorldDishesDatabaseGUI parent, Country country) 
    {
        super(parent, true);  // true for modal dialog
        initComponents();  // Initialize components
        this.setLocationRelativeTo(parent);  // Center the dialog relative to parent frame

        this.country = country;  // Set the country based on the parameter
        this.setTitle("Details of " + country.getName());  // Set dialog title
        this.setIconImage(Toolkit.getDefaultToolkit().getImage("src/FlagsImages/World.png"));
        displayInfo();  // Display the dish details
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * Constructor  setPicture() 
     * Description  This method constructs the image path using the specified folder and name,
                    creates an {@link ImageIcon} from the image file, retrieves the image, and
                    scales it to fit the provided JLabel's width and height. The scaled image
                    is then set as the icon of the JLabel.
     * @param       label JLabel
     * @param       folder String
     * @param       name String
     * Date         1/26/2025
     * History log  
     * @author      <i>Abigail Galung</i>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~**/
    public void setPicture(JLabel label, String folder, String name)
    {
        String image = folder + "/" + name + ".png";
        File imageFile = new File(image);
        ImageIcon icon;
        if (imageFile.exists()) 
        {
            icon = new ImageIcon(image);
        } 
        else 
        {
            // Use the default image if the specific dish image is missing
            icon = new ImageIcon("src/FlagsImages/World.png");
        }

        //ImageIcon icon = new ImageIcon(image);
        Image img = icon.getImage();
        Image newImg = img.getScaledInstance(label.getWidth(),
                label.getHeight(),Image.SCALE_SMOOTH);
        ImageIcon newIcon = new ImageIcon(newImg);
        label.setIcon(newIcon);
    }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * Constructor  displayInfo() 
     * Description  This method retrieves the player's name, age, correct answers, 
                    and totalQuestions then updates the JTextArea.
     * Date         1/26/2025
     * History log  
     * @author      <i>Abigail Galung</i>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~**/
    public void displayInfo()
    {
        if (country != null)
        {
            titleJLabel.setText(country.getName() + " Details ");
            String fileName = "src/CountryDetails/" + country.getName() + ".txt";
            File file = new File(fileName);
            
            StringBuilder details = new StringBuilder();
            if (file.exists()) {  // If the dish exists in the data folder, read from file
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        details.append(line).append("\n");
                    }
                } catch (IOException e) {
                    details.append("Error reading file: ").append(e.getMessage());
                }
            } 
            else 
            {  // If the dish is new, display from Country object
                details.append("Country name = ").append(country.getName()).append("\n");
                details.append("Favorite Dish = ").append(country.getDish()).append("\n");
                details.append("Population = ").append(country.getPopulation()).append(" millions").append("\n");
                details.append("Capital = ").append(country.getCapital()).append("\n");
                details.append("Area = ").append(country.getArea()).append(" square miles").append("\n");
                details.append("Currency = ").append(country.getCurrency()).append("\n");
                details.append("Link = ").append(country.getLink()).append("\n");
            }
            detailsJTextArea.setText(details.toString());
            String folderPath = "src/FlagsImages";  // Path to the folder containing dish images
            String imageName = country.getName();   // The name of the dish (image file name)
            setPicture(imageJLabel, folderPath, imageName);
        } 
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleJLabel = new javax.swing.JLabel();
        detailsJScrollPane = new javax.swing.JScrollPane();
        detailsJTextArea = new javax.swing.JTextArea();
        closeJButton = new javax.swing.JButton();
        imageJLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setType(java.awt.Window.Type.UTILITY);

        titleJLabel.setFont(new java.awt.Font("Apple Chancery", 3, 30)); // NOI18N
        titleJLabel.setForeground(new java.awt.Color(0, 153, 153));

        detailsJTextArea.setEditable(false);
        detailsJTextArea.setColumns(20);
        detailsJTextArea.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        detailsJTextArea.setLineWrap(true);
        detailsJTextArea.setRows(5);
        detailsJTextArea.setWrapStyleWord(true);
        detailsJScrollPane.setViewportView(detailsJTextArea);

        closeJButton.setMnemonic('C');
        closeJButton.setText("Close");
        closeJButton.setToolTipText("Close the form");
        closeJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeJButtonActionPerformed(evt);
            }
        });

        imageJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/FlagsImages/World.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(detailsJScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 558, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addComponent(titleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(imageJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(48, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(closeJButton, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(278, 278, 278))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(titleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(imageJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addComponent(detailsJScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(closeJButton, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method        closeJButtonActionPerformed()
    * Description   Closes the Details form only
    * @author       <i>Abigail Galung</i> 
    * Date          1/26/2025
    * History Log   
    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void closeJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeJButtonActionPerformed
        this.dispose();
    }//GEN-LAST:event_closeJButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton closeJButton;
    private javax.swing.JScrollPane detailsJScrollPane;
    private javax.swing.JTextArea detailsJTextArea;
    private javax.swing.JLabel imageJLabel;
    private javax.swing.JLabel titleJLabel;
    // End of variables declaration//GEN-END:variables
}
