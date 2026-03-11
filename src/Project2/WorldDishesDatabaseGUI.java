package Project2;

import java.awt.Desktop;
import java.awt.Toolkit;
import java.awt.print.PrinterException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.DefaultListModel;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.filechooser.FileNameExtensionFilter;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * Class        WorldDishesDatabaseGUI.java
 * Project      World Dishes Database
 * Description  This project uses data gathered in Project 1 to display 
 *              information about world dishes using JDBC with basic SQL 
 *              statements to maintain a simple world dishes database. The Java 
 *              GUI-based program allows the user to manage a simple world 
 *              dishes database with ability to display, add, edit/modify, 
 *              delete and searches dishes contained in countries database. 
 * File         WorldDishesDatabaseGUI.java
 * Platform     jdk 22; NetBeans IDE 18; MacOS
 * Course       CS 143, Edmonds College
 * Hours        6 hours and 45 minutes
 * Date         2/18/2025
 * History log  
 * @author	<i>Abigail Galung</i>
 * @version 	%1% %2%
 * @see     	javax.swing.JFrame
 * @see         java.util.ArrayList
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class WorldDishesDatabaseGUI extends JFrame implements MySQLConnection
{
    private static String COUNTRY_TEXT_FILE = "src/CountriesData/Countries1.txt";
    private final static ArrayList<Country> countries = new ArrayList();
    private DefaultListModel<String> countriesmodel = new DefaultListModel<>();
    private Country myCountry = new Country();
    private String tableName;
    private int sizeOfDB;
    private String currentID;
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  WorldDishesDatabaseGUI()-default constructor
     * Description  Create an instance of the GUI form and sets icon image.
     * Date         2/18/2025
     * History Log  
     * @author      <i>Abigail Galung</i>
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/   
    public WorldDishesDatabaseGUI() 
    {
        try
        {
            initComponents();        
            this.getRootPane().setDefaultButton(addJButton);
            this.setIconImage(Toolkit.getDefaultToolkit().getImage("src/DishesImages/Dishes_small.png"));
            setLocationRelativeTo(null);
            //read from text file and fill ArrayList
            readFromTextFile(COUNTRY_TEXT_FILE);
            //obtain connections constants from interface
            Connection con = DriverManager.getConnection(DB_URL, USER, PASS);
            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            
            //Retrieving the data to get count on how many records are in the DB
            tableName = "Countries1";

            ResultSet rs = stmt.executeQuery("SELECT count(*) FROM " + tableName);
            rs.next();
            //Moving the cursor to the last row
            sizeOfDB = rs.getInt("count(*)");   // = countries.size();
            
            String query = "SELECT * FROM " + tableName;
            rs = stmt.executeQuery(query);
            
            // Create an ArrayList to store country names
            ArrayList<String> countryNames = new ArrayList<>();
            
            // Populate the list with country names
            while (rs.next()) 
            {
                countryNames.add(rs.getString("Name"));
            }
            
            // Populate the JList with actual data
            countriesJList.setListData(countryNames.toArray(new String[0]));
            
            // Ensure a valid selection and display first country's data
            if (!countryNames.isEmpty()) 
            {
                countriesJList.setSelectedIndex(0);
                display(searchCountry(countryNames.get(0))); 
            }            
        }
        catch(SQLException exp)
        {
            // Show error message
            exp.printStackTrace();
            JOptionPane.showMessageDialog(null, "Input error -- SQL error.",
                    "SQL Error!", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       display()
     * Description  Show information about the country passed as parameter.
     * @param       myCountry Country
     * @author      <i>Abigail Galung</i>
     * Date         2/18/2025
     * History Log      
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void display(Country myCountry)
    {
        countryJTextField.setText(myCountry.getName());
        dishJTextField.setText(myCountry.getDish());
        populationJTextField.setText(String.valueOf(myCountry.getPopulation()));
        capitalJTextField.setText(myCountry.getCapital());
        areaJTextField.setText(String.valueOf(myCountry.getArea()));
        currencyJTextField.setText(myCountry.getCurrency());
        linkJTextField.setText(myCountry.getLink());
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * Method       displayDish()
     * Description  Displays dish in JList sorted by SQL statement.
     * @author      <i>Abigail Galung</i>
     * Date         2/18/2025
     * History Log  10/10/2024
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void displayDish()
    {
        countriesmodel = new DefaultListModel();
        countries.clear();
        try
        {
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            String query = "";
            String selectedCountry = countriesJList.getSelectedValue();

            int location = countriesJList.getSelectedIndex(); 
            if(location < 0)
                countriesJList.setSelectedIndex(0);
            else
                countriesJList.setSelectedIndex(location);  

            if (nameJRadioButtonMenuItem.isSelected())
            {
                query = "SELECT * FROM " + tableName + " ORDER BY Name";
                ResultSet rs = stmt.executeQuery(query);
                countriesmodel.clear();
                while(rs.next())
                {
                    Country temp = new Country(rs.getString("Name"), rs.getString("Dish"),
                                   rs.getDouble("Population"), rs.getString("Capital"),
                                   rs.getDouble("Area"), rs.getString("Currency"), rs.getString("Link"));
                    countries.add(temp);
                    countriesmodel.addElement(rs.getString("Name"));
                }
            }
            else
            {
                query = "SELECT * FROM " + tableName + " ORDER BY Population DESC";
                ResultSet rs = stmt.executeQuery(query);
                countriesmodel.clear();
                while(rs.next())
                {
                    Country temp = new Country(rs.getString("Name"), rs.getString("Dish"),
                                   rs.getDouble("Population"), rs.getString("Capital"),
                                   rs.getDouble("Area"), rs.getString("Currency"), rs.getString("Link"));
                    countries.add(temp);
                    countriesmodel.addElement(rs.getString("Name") + "," + rs.getFloat("Population"));
                }
            }
            countriesJList.setModel(countriesmodel);
            
            if (selectedCountry != null && countriesmodel.contains(selectedCountry)) 
            {
                countriesJList.setSelectedValue(selectedCountry, true);
            } 
            else if (!countriesmodel.isEmpty()) 
            {
                countriesJList.setSelectedIndex(0);  // Default to first item
            }
            stmt.close();
            conn.close();
        }
        catch (SQLException e) 
        {
            e.printStackTrace(); 
        }  
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       searchCountry()
     * Description  Search Country in DB by country name.
     * Date:        2/21/2025
     * @author      <i>Abigail Galung</i>
     * @param       country String
     * @return      myCountry country
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    private Country searchCountry(String country)
    {
        try
        { 
            //Make connection to MySQL DB
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            myCountry = new Country();        // Create a new country

            //Set prepared statement query to search for country by country name
            String query = "SELECT * FROM " + tableName + " WHERE Name = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, country);
            ResultSet results = pstmt.executeQuery();
            if (results.next())
            {
                myCountry.setName(results.getString(1));
                myCountry.setDish(results.getString(2));
                myCountry.setPopulation(results.getDouble(3));
                myCountry.setCapital(results.getString(4));
                myCountry.setArea(results.getDouble(5));
                myCountry.setCurrency(results.getString(6));
                myCountry.setLink(results.getString(7));
            }
            else
            {
                return null;
            }
            results.close();    //Close the result set
            pstmt.close();      //Close the prepared statement
            conn.close();       //Close the connection
            //Return the country
            return myCountry;
        }
        catch(SQLException e)
        {
            JOptionPane.showMessageDialog(null, "Error searching database for country", 
                    "Search Error", JOptionPane.ERROR_MESSAGE);
            return new Country();
        }        
   }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       readFromTextFile()
     * Description  Reads text file and creates an arraylist with persons.
     * Date:        2/21/2025
     * @author      <i>Abigail Galung</i>
     * @param       textFile String
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void readFromTextFile(String textFile)
    {        
        try
        {            
            FileReader freader = new FileReader(textFile);
            BufferedReader input = new BufferedReader(freader);
            String line = input.readLine();     //Read the first line
            
            while(line != null)
            {
                Country tempCountry = new Country();
                StringTokenizer token = new StringTokenizer(line, ",");
                while(token.hasMoreElements())
                {
                    tempCountry.setName(token.nextToken());
                    tempCountry.setDish(token.nextToken());
                    tempCountry.setPopulation(Double.parseDouble(token.nextToken()));
                    tempCountry.setCapital(token.nextToken());
                    tempCountry.setArea(Double.parseDouble(token.nextToken()));
                    tempCountry.setCurrency(token.nextToken());
                    tempCountry.setLink(token.nextToken());
                }
                countries.add(tempCountry);        //Add country to the arraylist
                line = input.readLine();
            }
            input.close();      //Close the BufferedReader
        }
        catch(FileNotFoundException fnfexp)
        {
            fnfexp.printStackTrace();
            JOptionPane.showMessageDialog(null, "Input error -- File not found.",
                    "File Not Found Error!", JOptionPane.ERROR_MESSAGE);
        }
        catch(IOException | NumberFormatException exp)
        {
            exp.printStackTrace();
            JOptionPane.showMessageDialog(null, "Input error -- File could not be read.",
                    "File Read Error!", JOptionPane.ERROR_MESSAGE);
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

        sortbuttonGroup = new javax.swing.ButtonGroup();
        titleJLabel = new javax.swing.JLabel();
        countriesJScrollPane = new javax.swing.JScrollPane();
        countriesJList = new javax.swing.JList<>();
        displayJPanel = new javax.swing.JPanel();
        countryJLabel = new javax.swing.JLabel();
        countryJTextField = new javax.swing.JTextField();
        dishJLabel = new javax.swing.JLabel();
        dishJTextField = new javax.swing.JTextField();
        populationJLabel = new javax.swing.JLabel();
        populationJTextField = new javax.swing.JTextField();
        capitalJLabel = new javax.swing.JLabel();
        capitalJTextField = new javax.swing.JTextField();
        areaJLabel = new javax.swing.JLabel();
        areaJTextField = new javax.swing.JTextField();
        currencyJLabel = new javax.swing.JLabel();
        currencyJTextField = new javax.swing.JTextField();
        linkJLabel = new javax.swing.JLabel();
        linkJTextField = new javax.swing.JTextField();
        controlJPanel = new javax.swing.JPanel();
        addJButton = new javax.swing.JButton();
        editJButton = new javax.swing.JButton();
        deleteJButton = new javax.swing.JButton();
        quitJButton = new javax.swing.JButton();
        dishJMenuBar = new javax.swing.JMenuBar();
        fileJMenu = new javax.swing.JMenu();
        newJMenuItem = new javax.swing.JMenuItem();
        printDishJMenuItem = new javax.swing.JMenuItem();
        printJMenuItem = new javax.swing.JMenuItem();
        fileJSeparator = new javax.swing.JPopupMenu.Separator();
        exitJMenuItem = new javax.swing.JMenuItem();
        sortJMenu = new javax.swing.JMenu();
        nameJRadioButtonMenuItem = new javax.swing.JRadioButtonMenuItem();
        populationJRadioButtonMenuItem = new javax.swing.JRadioButtonMenuItem();
        actionJMendatabaseJMenuu = new javax.swing.JMenu();
        addJMenuItem = new javax.swing.JMenuItem();
        deleteJMenuItem = new javax.swing.JMenuItem();
        editJMenuItem = new javax.swing.JMenuItem();
        searchJMenuItem = new javax.swing.JMenuItem();
        countryDetailsJMenuItem = new javax.swing.JMenuItem();
        dishDetailsJMenuItem = new javax.swing.JMenuItem();
        helpJMenu = new javax.swing.JMenu();
        aboutJMenuItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("World Dishes Database");
        setResizable(false);

        titleJLabel.setFont(new java.awt.Font("Apple Chancery", 2, 48)); // NOI18N
        titleJLabel.setForeground(new java.awt.Color(0, 153, 153));
        titleJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DishesImages/Dishes_small.png"))); // NOI18N
        titleJLabel.setText("World Dishes");

        countriesJList.setFont(new java.awt.Font("Helvetica Neue", 0, 18)); // NOI18N
        countriesJList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        countriesJList.setToolTipText("");
        countriesJList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                countriesJListValueChanged(evt);
            }
        });
        countriesJScrollPane.setViewportView(countriesJList);

        displayJPanel.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        displayJPanel.setMaximumSize(new java.awt.Dimension(400, 135));
        displayJPanel.setMinimumSize(new java.awt.Dimension(352, 135));
        displayJPanel.setPreferredSize(new java.awt.Dimension(400, 135));
        displayJPanel.setLayout(new java.awt.GridLayout(7, 2, 2, 8));

        countryJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        countryJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        countryJLabel.setText("Name of Country: ");
        displayJPanel.add(countryJLabel);

        countryJTextField.setEditable(false);
        countryJTextField.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        countryJTextField.setToolTipText("");
        displayJPanel.add(countryJTextField);

        dishJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        dishJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        dishJLabel.setText("Favored Dish: ");
        displayJPanel.add(dishJLabel);

        dishJTextField.setEditable(false);
        dishJTextField.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        dishJTextField.setToolTipText("");
        displayJPanel.add(dishJTextField);

        populationJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        populationJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        populationJLabel.setText("Population: ");
        displayJPanel.add(populationJLabel);

        populationJTextField.setEditable(false);
        populationJTextField.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        populationJTextField.setToolTipText("");
        displayJPanel.add(populationJTextField);

        capitalJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        capitalJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        capitalJLabel.setText("Capital:  ");
        displayJPanel.add(capitalJLabel);

        capitalJTextField.setEditable(false);
        capitalJTextField.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        capitalJTextField.setToolTipText("");
        displayJPanel.add(capitalJTextField);

        areaJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        areaJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        areaJLabel.setText("Area: ");
        displayJPanel.add(areaJLabel);

        areaJTextField.setEditable(false);
        areaJTextField.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        areaJTextField.setToolTipText("");
        displayJPanel.add(areaJTextField);

        currencyJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        currencyJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        currencyJLabel.setText("Currency: ");
        displayJPanel.add(currencyJLabel);

        currencyJTextField.setEditable(false);
        currencyJTextField.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        currencyJTextField.setToolTipText("");
        displayJPanel.add(currencyJTextField);

        linkJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        linkJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        linkJLabel.setText("Link to YouTube: ");
        displayJPanel.add(linkJLabel);

        linkJTextField.setEditable(false);
        linkJTextField.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        linkJTextField.setForeground(new java.awt.Color(0, 102, 255));
        linkJTextField.setToolTipText("Click on the link to watch opera");
        linkJTextField.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                linkJTextFieldMouseClicked(evt);
            }
        });
        displayJPanel.add(linkJTextField);

        controlJPanel.setLayout(new java.awt.GridLayout(1, 4, 4, 4));

        addJButton.setBackground(new java.awt.Color(204, 255, 204));
        addJButton.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        addJButton.setMnemonic('A');
        addJButton.setText("Add");
        addJButton.setToolTipText("Add new data");
        addJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addJButtonActionPerformed(evt);
            }
        });
        controlJPanel.add(addJButton);

        editJButton.setBackground(new java.awt.Color(204, 255, 204));
        editJButton.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        editJButton.setMnemonic('E');
        editJButton.setText("Edit");
        editJButton.setToolTipText("Edit current data");
        editJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editJButtonActionPerformed(evt);
            }
        });
        controlJPanel.add(editJButton);

        deleteJButton.setBackground(new java.awt.Color(204, 255, 204));
        deleteJButton.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        deleteJButton.setMnemonic('D');
        deleteJButton.setText("Delete");
        deleteJButton.setToolTipText("Delete data");
        deleteJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteJButtonActionPerformed(evt);
            }
        });
        controlJPanel.add(deleteJButton);

        quitJButton.setBackground(new java.awt.Color(204, 255, 204));
        quitJButton.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        quitJButton.setMnemonic('x');
        quitJButton.setText("Exit");
        quitJButton.setToolTipText("End application");
        quitJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quitJButtonActionPerformed(evt);
            }
        });
        controlJPanel.add(quitJButton);

        fileJMenu.setMnemonic('F');
        fileJMenu.setText("File");

        newJMenuItem.setMnemonic('N');
        newJMenuItem.setText("New");
        newJMenuItem.setToolTipText("Open New Countries DB");
        newJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(newJMenuItem);

        printDishJMenuItem.setMnemonic('P');
        printDishJMenuItem.setText("Print ");
        printDishJMenuItem.setToolTipText("Print Dish Info");
        printDishJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printDishJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(printDishJMenuItem);

        printJMenuItem.setMnemonic('t');
        printJMenuItem.setText("Print Form");
        printJMenuItem.setToolTipText("Print form as GUI");
        printJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(printJMenuItem);
        fileJMenu.add(fileJSeparator);

        exitJMenuItem.setMnemonic('x');
        exitJMenuItem.setText("Exit");
        exitJMenuItem.setToolTipText("End application");
        exitJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(exitJMenuItem);

        dishJMenuBar.add(fileJMenu);

        sortJMenu.setMnemonic('S');
        sortJMenu.setText("Sort");
        sortJMenu.setToolTipText("");

        sortbuttonGroup.add(nameJRadioButtonMenuItem);
        nameJRadioButtonMenuItem.setMnemonic('N');
        nameJRadioButtonMenuItem.setSelected(true);
        nameJRadioButtonMenuItem.setToolTipText("Sort countries by country name");
        nameJRadioButtonMenuItem.setLabel("By Name");
        nameJRadioButtonMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameJRadioButtonMenuItemActionPerformed(evt);
            }
        });
        sortJMenu.add(nameJRadioButtonMenuItem);

        sortbuttonGroup.add(populationJRadioButtonMenuItem);
        populationJRadioButtonMenuItem.setMnemonic('B');
        populationJRadioButtonMenuItem.setText("By Population");
        populationJRadioButtonMenuItem.setToolTipText("Sort countries by population");
        populationJRadioButtonMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                populationJRadioButtonMenuItemActionPerformed(evt);
            }
        });
        sortJMenu.add(populationJRadioButtonMenuItem);

        dishJMenuBar.add(sortJMenu);

        actionJMendatabaseJMenuu.setMnemonic('t');
        actionJMendatabaseJMenuu.setText("Database Management");

        addJMenuItem.setMnemonic('A');
        addJMenuItem.setText("Add ");
        addJMenuItem.setToolTipText("Add new dish");
        addJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addJMenuItemActionPerformed(evt);
            }
        });
        actionJMendatabaseJMenuu.add(addJMenuItem);

        deleteJMenuItem.setMnemonic('D');
        deleteJMenuItem.setText("Delete ");
        deleteJMenuItem.setToolTipText("Delete dish");
        deleteJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteJMenuItemActionPerformed(evt);
            }
        });
        actionJMendatabaseJMenuu.add(deleteJMenuItem);

        editJMenuItem.setMnemonic('E');
        editJMenuItem.setText("Edit ");
        editJMenuItem.setToolTipText("Edit selected dish");
        editJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editJMenuItemActionPerformed(evt);
            }
        });
        actionJMendatabaseJMenuu.add(editJMenuItem);

        searchJMenuItem.setMnemonic('r');
        searchJMenuItem.setText("Search ");
        searchJMenuItem.setToolTipText("Search dish");
        searchJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchJMenuItemActionPerformed(evt);
            }
        });
        actionJMendatabaseJMenuu.add(searchJMenuItem);

        countryDetailsJMenuItem.setMnemonic('C');
        countryDetailsJMenuItem.setText("Country Details");
        countryDetailsJMenuItem.setToolTipText("Display picture of flag and details of selected country");
        countryDetailsJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                countryDetailsJMenuItemActionPerformed(evt);
            }
        });
        actionJMendatabaseJMenuu.add(countryDetailsJMenuItem);

        dishDetailsJMenuItem.setMnemonic('h');
        dishDetailsJMenuItem.setText("Dish Details");
        dishDetailsJMenuItem.setToolTipText("Display information about the selected dish ");
        dishDetailsJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dishDetailsJMenuItemActionPerformed(evt);
            }
        });
        actionJMendatabaseJMenuu.add(dishDetailsJMenuItem);

        dishJMenuBar.add(actionJMendatabaseJMenuu);

        helpJMenu.setMnemonic('H');
        helpJMenu.setText("Help");
        helpJMenu.setToolTipText("");

        aboutJMenuItem.setMnemonic('A');
        aboutJMenuItem.setText("About");
        aboutJMenuItem.setToolTipText("Display About Form");
        aboutJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aboutJMenuItemActionPerformed(evt);
            }
        });
        helpJMenu.add(aboutJMenuItem);

        dishJMenuBar.add(helpJMenu);

        setJMenuBar(dishJMenuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(167, 167, 167)
                .addComponent(titleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(184, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(controlJPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(countriesJScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(displayJPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 417, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(titleJLabel)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(countriesJScrollPane)
                    .addComponent(displayJPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 367, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(controlJPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method        newCountriesJMenuActionPerformed()
    * Description   Show a JFileChooser with an OpenDialog to select a
    *               different countries Database.
    * @param        evt ActionEvent
    * @author       <i>Abigail Galung</i>
    * Date          2/21/2025
    * History Log   
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void newJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newJMenuItemActionPerformed
        JFileChooser chooser = new JFileChooser("src/CountriesData");
        //Filter only txt files
        FileNameExtensionFilter filter = new FileNameExtensionFilter(
            "Txt Files", "txt");
        chooser.setFileFilter(filter);
        int choice = chooser.showOpenDialog(null);
        if (choice == JFileChooser.APPROVE_OPTION)
        {
            //Clear existing country ArrayList and JList
            countries.clear();
            countriesJList.removeAll();
            File chosenFile = chooser.getSelectedFile();
            String file = "src/CountriesData/" + chosenFile.getName();

            //need to update fileName to save changes in correct file--cannot be final
            COUNTRY_TEXT_FILE = file;
            tableName = chosenFile.getName().replace(".txt", "");

            System.out.println("file = " + file);
            readFromTextFile(file);
            ArrayList<String> countryNames = new ArrayList<>();
           
            for (Country c : countries) 
            {
                countryNames.add(c.getName());
            }
            countriesJList.setListData(countryNames.toArray(new String[0])); // Update JList
            
            // Select the first country and display its details
            if (!countries.isEmpty()) 
            {
                display(countries.get(0)); // Show first country details in JTextFields
            }
           displayDish(); 
        }
        else    //weird I/O error
        {
            JOptionPane.showMessageDialog(null, "Unable to read file",
                "File Input Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_newJMenuItemActionPerformed
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       printFormJMenuItemActionPerformed()
     * Description  Event handler to print the for as a GUI. Calls the
     *              PrintUtilities class printComponent method.
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void printJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printJMenuItemActionPerformed
        PrintUtilities.printComponent(this);
    }//GEN-LAST:event_printJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    *    Method        printDishJMenuItemActionPerformed()
    *    Description   Event handler to print detail of selected dish 
    *    @param        evt ActionEvent
    *    @author       <i>Abigail Galung</i>
    *    Date          2/21/2025
    *    History Log   
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void printDishJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printDishJMenuItemActionPerformed
        displayDish();
        String selectedCountryName = countriesJList.getSelectedValue();
        if (selectedCountryName == null) 
        {
            JOptionPane.showMessageDialog(null, "Please select a country to print.");
            return;
        }
        if (selectedCountryName.contains(","))
        {
            selectedCountryName = selectedCountryName.split(",")[0];  // Get only the country name before the comma
        }
        Country temp = searchCountry(selectedCountryName); // Fetch the country object
        if (temp == null) 
        {
            JOptionPane.showMessageDialog(null, "Error retrieving country details.");
            return;
        }

        String output = "\nName of Country: " + temp.getName() + "\n" +
                        "Dish: " + temp.getDish() + "\n" +
                        "Population: " + temp.getPopulation() + "\n" +
                        "Capital: " + temp.getCapital() + "\n" +
                        "Area: " + temp.getArea() + "\n" +
                        "Currency: " + temp.getCurrency() + "\n" +
                        "Link: " + temp.getLink();

        JTextArea printCountry = new JTextArea(output);
        printCountry.setEditable(false);

        try 
        {
            printCountry.print();
            System.out.println("Printed country = " + output);
        }
        catch (PrinterException ex)
        {
            JOptionPane.showMessageDialog(null, "Country not Printed",
                    "Print Error", JOptionPane.WARNING_MESSAGE);
        }        
    }//GEN-LAST:event_printDishJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       exitJMenuItemActionPerformed()
     * Description  Event handler to end the application.
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log     
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void exitJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitJMenuItemActionPerformed
        quitJButtonActionPerformed(evt);
    }//GEN-LAST:event_exitJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method        dishNameJRadioButtonMenuItemActionPerformed()
    * Description   Event handler for dishNameJRadioButtonMenuItem to display
    *               dish alphabetically.
    * @param        evt ActionEvent
    * @author       <i>Abigail Galung</i>
    * Date          2/21/2025
    * History Log   
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void nameJRadioButtonMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameJRadioButtonMenuItemActionPerformed
        displayDish();
    }//GEN-LAST:event_nameJRadioButtonMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method        populationJRadioButtonMenuItemActionPerformed()
    * Description   Event handler for populationJRadioButtonMenuItem to display
    *               population ascendingly.
    * @param        evt ActionEvent
    * @author       <i>Abigail Galung</i>
    * Date          2/21/2025
    * History Log   
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void populationJRadioButtonMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_populationJRadioButtonMenuItemActionPerformed
        displayDish();
    }//GEN-LAST:event_populationJRadioButtonMenuItemActionPerformed
   /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       addJButtonActionPerformed()
     * Description  Add a new dish. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void addJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addJMenuItemActionPerformed
        addJButtonActionPerformed(evt);
    }//GEN-LAST:event_addJMenuItemActionPerformed
   /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       deleteJButtonActionPerformed()
     * Description  Delete a selected dish. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void deleteJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteJMenuItemActionPerformed
        deleteJButtonActionPerformed(evt);
    }//GEN-LAST:event_deleteJMenuItemActionPerformed
   /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       editJButtonActionPerformed()
     * Description  Edit a selected dish. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void editJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editJMenuItemActionPerformed
        editJButton.doClick();
    }//GEN-LAST:event_editJMenuItemActionPerformed
/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Method       searchJMenuItemActionPerformed()
 * Description  Search for a dish.
 * @param       evt java.awt.event.ActionEvent
 * @author      <i>Abigail Galung</i>
 * Date         2/21/2025
 * History Log  
 *</pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void searchJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchJMenuItemActionPerformed
        //Find specified country
        String searchTerm = JOptionPane.showInputDialog("Enter name of country");

        if (searchTerm == null || searchTerm.trim().isEmpty()) 
        {
            JOptionPane.showMessageDialog(null, 
                    "Please enter name of country", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        else
        {

            String query = "SELECT * FROM " + tableName + " WHERE " +
                       "Name LIKE ?";
            try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                 PreparedStatement pstmt = conn.prepareStatement(query)) 
            {               
                pstmt.setString(1, "%" + searchTerm + "%"); 
                ResultSet rs = pstmt.executeQuery();

                // Process search results
                boolean found = false;
                String countryName = "";
                
                while (rs.next()) 
                {
                    found = true;
                    countryName = rs.getString("Name");
                    Country country = new Country(
                        rs.getString("Name"),
                        rs.getString("Dish"),
                        rs.getDouble("Population"),
                        rs.getString("Capital"),
                        rs.getDouble("Area"),
                        rs.getString("Currency"),
                            rs.getString("Link")
                    );
                    display(country);
                    updateJListWithResults(countryName);
                    displayDish();
                }
                if (!found) 
                {  // If no country was found
                    JOptionPane.showMessageDialog(null, 
                            "No country found matching the name: " + searchTerm, 
                            "Search Result", JOptionPane.ERROR_MESSAGE);
                }
            }
            catch (SQLException exp) 
            {
                exp.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error retrieving search results", "Error!", JOptionPane.ERROR_MESSAGE);
            }
        } 
    }//GEN-LAST:event_searchJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       updateJListWithResults()
     * Description  Update the JList and highlight the selected country.
     * @param       countryName String
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log  
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/    
    private void updateJListWithResults(String countryName) 
    {
        for (int i = 0; i < countriesmodel.getSize(); i++) 
        {
            // Get the country name from the list item (split if there are additional parts like population)
            String listItem = countriesmodel.getElementAt(i).toString();
            String listItemName = listItem.split(",")[0].trim(); // Extract the name part only

            // Check if the extracted name matches the provided country name
            if (listItemName.equals(countryName)) 
            {
                countriesJList.setSelectedIndex(i); // Select the new country
                countriesJList.ensureIndexIsVisible(i); // Scroll to selection if needed
                break;
            }
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       aboutJMenuItemActionPerformed()
     * Description  Create an About form and show it. 
     * @param       evt java.awt.event.KeyEvent
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void aboutJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aboutJMenuItemActionPerformed
        About aboutWindow = new About(this, true);
        aboutWindow.setVisible(true);
    }//GEN-LAST:event_aboutJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       countryDetailsJMenuItemActionPerformed()
     * Description  Show a details dialog about the selected country.
     * @param       evt java.awt.event.KeyEvent
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void countryDetailsJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_countryDetailsJMenuItemActionPerformed
        String selectedValue = countriesJList.getSelectedValue(); // Get selected JList value

            if (selectedValue != null) 
            {
                // If population is included in the list item, extract only the country name
                String selectedCountryName = selectedValue.split(",")[0].trim(); 

                Country selectedCountry = searchCountry(selectedCountryName); // Fetch country by name

                if (selectedCountry != null) 
                {
                    // Create the CountryDetails dialog and pass the parent and selected country
                    CountryDetails countryDetailsDialog = new CountryDetails(this, selectedCountry);  
                    countryDetailsDialog.setModal(true);  // Make it modal (blocks input to other windows)
                    countryDetailsDialog.setVisible(true);  // Show the dialog
                } 
                else 
                {
                    JOptionPane.showMessageDialog(this, 
                            "No Countries available.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } 
            else 
            {
                JOptionPane.showMessageDialog(this, 
                        "No country selected.", "Error", JOptionPane.ERROR_MESSAGE);
            }
    }//GEN-LAST:event_countryDetailsJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       dishDetailsJMenuItemActionPerformed()
     * Description  Show a details dialog about the selected dish.
     * @param       evt java.awt.event.KeyEvent
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void dishDetailsJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dishDetailsJMenuItemActionPerformed
        String selectedValue = countriesJList.getSelectedValue(); // Get selected JList value

            if (selectedValue != null) 
            {
                // If population is included in the list item, extract only the country name
                String selectedCountryName = selectedValue.split(",")[0].trim(); 

                Country selectedCountry = searchCountry(selectedCountryName); // Fetch country by name

                if (selectedCountry != null) 
                {
                    // Open the dish details dialog with the correct country details
                    DishDetails dishDetailsDialog = new DishDetails(this, selectedCountry);
                    dishDetailsDialog.setModal(true);
                    dishDetailsDialog.setVisible(true);
                } 
                else 
                {
                    JOptionPane.showMessageDialog(this, 
                            "No Dish available.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } 
            else 
            {
                JOptionPane.showMessageDialog(this, 
                        "No country selected.", "Error", JOptionPane.ERROR_MESSAGE);
            }
    }//GEN-LAST:event_dishDetailsJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       exists()
     * Description  Check if parameter-given country exists in the DB. 
     * @param       myCountry Country
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private boolean exists(Country myCountry)
    {
        boolean found = false;
        try {
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            String query = "SELECT COUNT(*) FROM " + tableName + 
                           " WHERE Name = ? AND Dish = ? AND Population = ? "
                    + "AND Capital = ? AND Area = ? AND Currency = ? AND Link = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, myCountry.getName());
            pstmt.setString(2, myCountry.getDish());
            pstmt.setDouble(3, myCountry.getPopulation());
            pstmt.setString(4, myCountry.getCapital());
            pstmt.setDouble(5, myCountry.getArea());
            pstmt.setString(6, myCountry.getCurrency());
            pstmt.setString(7, myCountry.getLink());

            ResultSet rs = pstmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                found = true; // A matching record exists
            }

            rs.close();
            pstmt.close();
            conn.close();
        } catch (SQLException exp) {
            exp.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error checking for duplicate country.",
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        return found;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       addCountry()
     * Description  Check if parameter-given country exists in the DB. 
     * @param       country Country
     * @param       tableName String
     * @author      <i>Abigail Galung</i>
     * Date         2/21/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean addCountry(Country country, String tableName) 
    {
        String checkCountrySQL = "SELECT COUNT(*) FROM " + tableName + " WHERE name = ?";
        String insertCountrySQL = "INSERT INTO " + tableName + " (Name, Dish, Population, Capital, Area, Currency, Link) VALUES (?, ?, ?, ?, ?, ?, ?)";

        // Check if country already exists
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement checkStmt = conn.prepareStatement(checkCountrySQL)) 
        {

            // Check if the country exists
            checkStmt.setString(1, country.getName());
            try (ResultSet rs = checkStmt.executeQuery()) 
            {
                rs.next();
                if (rs.getInt(1) > 0) 
                {
                    JOptionPane.showMessageDialog(null, 
                         country.getName() + " already exists",
                        "Duplicate Country",
                        JOptionPane.ERROR_MESSAGE);
                    return false;  // Country already exists, do not add
                }
            }

            // Proceed with insertion if country does not exist
            try (PreparedStatement pstmtCountry = conn.prepareStatement(insertCountrySQL);)
            {

                // Insert country details into the main table
                pstmtCountry.setString(1, country.getName());
                pstmtCountry.setString(2, country.getDish());
                pstmtCountry.setDouble(3, country.getPopulation());
                pstmtCountry.setString(4, country.getCapital());
                pstmtCountry.setDouble(5, country.getArea());
                pstmtCountry.setString(6, country.getCurrency());
                pstmtCountry.setString(7, country.getLink());
                pstmtCountry.executeUpdate();

                System.out.println("Country '" + country.getName() + "' added successfully.");
                return true;  // Country was added successfully
            }

        }
        catch (SQLException e) 
        {
            System.out.println("Error adding country: " + e.getMessage());
            return false;  // Error occurred while adding the country
        }
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method        addJButtonActionPerformed()
    * Description   Event handler for adding a country by invoking the AddCountry
    *               form. No empty or duplicate country is added. The new country
    *               is added to the JList and saved in the Country.txt file.
    * @param        evt ActionEvent
    * @author       <i>Abigail Galung</i>
    * Date          2/21/2025
    * History Log   
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void addJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addJButtonActionPerformed
        String message = "Country not added.";
        try
        {
            Add myAddForm = new Add(this, true);
            myAddForm.setVisible(true);
            //String lastIndex;
            // Got the new country
            Country newCountry = myAddForm.getCountry();
            if (newCountry != null) 
            {
            // Call the addCountry method to check for duplicates and insert the new country
            boolean isAdded = addCountry(newCountry, tableName);

            if (isAdded) 
            {
                // If the country was successfully added
                countries.add(newCountry);  // Add to the local list
                display(newCountry);         // Display the new country in the UI
                displayDish();               // Display any related dish info (if applicable)
                sizeOfDB++;                  // Update the database size (if needed)

                String newlyAddedCountry = newCountry.getName(); 
                updateJListWithResults(newlyAddedCountry);  // Update the JList to reflect changes
            }
            else
            {
                message = "Country not added--already exist";
                //display(newCountry);
            }
        }
        }
        catch(NullPointerException exp)
        {
            JOptionPane.showMessageDialog(null, message, "Input Error",
                JOptionPane.WARNING_MESSAGE);
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error updating to database",
                "Error!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_addJButtonActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method        editJButtonActionPerformed()
    * Description   Event handler for editJButton to edit selected country.
    * @param        evt ActionEvent
    * @author       <i>Abigail Galung</i>
    * Date          2/21/2025
    * History Log   
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void editJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editJButtonActionPerformed
        String message = "Country not edited.";
        try
        {
            currentID = countryJTextField.getText();
            myCountry = searchCountry(currentID);

            Edit myEditForm = new Edit(myCountry);
            myEditForm.setVisible(true);

            Country editCountry = myEditForm.getCountry();
            
            if(editCountry != null) // && !exists(editPerson))
            {
                editCountry.setName(currentID);

                Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                String query = "UPDATE " + tableName + " SET Dish = ?, Population = ?, Capital = ?, Area = ?, Currency = ?, Link = ? WHERE Name = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, editCountry.getDish());
                pstmt.setDouble(2, editCountry.getPopulation());
                pstmt.setString(3, editCountry.getCapital());
                pstmt.setDouble(4, editCountry.getArea());
                pstmt.setString(5, editCountry.getCurrency());
                pstmt.setString(6, editCountry.getLink());
                pstmt.setString(7, currentID);
                
                pstmt.executeUpdate();
                pstmt.close();
                conn.close();
                for (int i = 0; i < countries.size(); i++) 
                {
                    if (countries.get(i).getName().equals(currentID)) 
                    {
                        countries.set(i, editCountry);
                        break;
                    }
                }
                displayDish();
                display(editCountry);
            }
            else
            {
                JOptionPane.showMessageDialog(null, message,
                    "Error!", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
            JOptionPane.showMessageDialog(null, message,
                    "Error!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_editJButtonActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method        deleteJButtonActionPerformed()
    * Description   Event handler for deleteJMenuItem to delete selected country
    * @param        evt ActionEvent
    * @author       <i>Abigail Galung</i>
    * Date          2/21/2025
    * History Log   
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void deleteJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteJButtonActionPerformed
        //Get the selected country
        String index = countryJTextField.getText(); 
        Country countryToDelete = searchCountry(index);
        //Determine if the user still wants to delete the data
        int result = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete "
            + countryToDelete.getName() + "?", "Delete Country", JOptionPane.YES_NO_OPTION);
        if(result == JOptionPane.YES_OPTION)
        {
            //Remove the data form the DB && update DB
            try
            {
                Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                Statement stmt = conn.createStatement();

                //Set the data information
                String query = "DELETE FROM " + tableName + " WHERE Name = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, index);
                //execute the preparedstatement
                pstmt.execute();

                query = "SELECT * FROM " + tableName;
                ResultSet rs = stmt.executeQuery(query);
                rs.next();
                index = rs.getString("Name");

                display(searchCountry(index));   //display first record
                displayDish();
                conn.close();
            }
            catch(SQLException exp)
            {
                exp.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error deleting.",
                    "Error!", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_deleteJButtonActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       quitJButtonActionPerformed()
     * Description  Event handler to end the application.
     * @author      <i>Abigail Galung</i>
     * Date         2/18/2025
     * History Log      
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void quitJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quitJButtonActionPerformed
        System.exit(0);
    }//GEN-LAST:event_quitJButtonActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method        countriesJListValueChanged()
    * Description   Event handler for countriesJListValueChanged to update
    *               information on selected country
    * @param        evt ListSelectionEvent
    * @author       <i>Abigail Galung</i>
    * Date          2/21/2024
    * History Log   
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void countriesJListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_countriesJListValueChanged
        int index = countriesJList.getSelectedIndex(); // Get the selected index
        if (index >= 0) 
        {
            // Get the selected country name
            String selectedValue = countriesJList.getSelectedValue();
            String selectedCountryName = selectedValue.split(",")[0].trim(); 

            // Find the country object based on the name
            Country selectedCountry = searchCountry(selectedCountryName);

            // Display the selected country's information
            if (selectedCountry != null) 
            {
                display(selectedCountry);
            }
        }       
    }//GEN-LAST:event_countriesJListValueChanged

    private void linkJTextFieldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_linkJTextFieldMouseClicked
        try
        {
            String url = linkJTextField.getText();
            Desktop.getDesktop().browse(new URI(url));
        }
        catch (IOException | URISyntaxException exp)
        {
            exp.printStackTrace();
        }
    }//GEN-LAST:event_linkJTextFieldMouseClicked
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method        main()
    * Description   Call the constructor to create an instance of the form
    * @param        args are the command line strings
    * @author       <i>Abigail Galung</i>
    * Date          2/18/2025
    * History Log   
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static void main(String args[]) 
    {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(WorldDishesDatabaseGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(WorldDishesDatabaseGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(WorldDishesDatabaseGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(WorldDishesDatabaseGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        Splash mySplash = new Splash(4000);
        mySplash.showSplash();

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() 
        {
            public void run() 
            {
                new WorldDishesDatabaseGUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem aboutJMenuItem;
    private javax.swing.JMenu actionJMendatabaseJMenuu;
    private javax.swing.JButton addJButton;
    private javax.swing.JMenuItem addJMenuItem;
    private javax.swing.JLabel areaJLabel;
    private javax.swing.JTextField areaJTextField;
    private javax.swing.JLabel capitalJLabel;
    private javax.swing.JTextField capitalJTextField;
    private javax.swing.JPanel controlJPanel;
    private javax.swing.JList<String> countriesJList;
    private javax.swing.JScrollPane countriesJScrollPane;
    private javax.swing.JMenuItem countryDetailsJMenuItem;
    private javax.swing.JLabel countryJLabel;
    private javax.swing.JTextField countryJTextField;
    private javax.swing.JLabel currencyJLabel;
    private javax.swing.JTextField currencyJTextField;
    private javax.swing.JButton deleteJButton;
    private javax.swing.JMenuItem deleteJMenuItem;
    private javax.swing.JMenuItem dishDetailsJMenuItem;
    private javax.swing.JLabel dishJLabel;
    private javax.swing.JMenuBar dishJMenuBar;
    private javax.swing.JTextField dishJTextField;
    private javax.swing.JPanel displayJPanel;
    private javax.swing.JButton editJButton;
    private javax.swing.JMenuItem editJMenuItem;
    private javax.swing.JMenuItem exitJMenuItem;
    private javax.swing.JMenu fileJMenu;
    private javax.swing.JPopupMenu.Separator fileJSeparator;
    private javax.swing.JMenu helpJMenu;
    private javax.swing.JLabel linkJLabel;
    private javax.swing.JTextField linkJTextField;
    private javax.swing.JRadioButtonMenuItem nameJRadioButtonMenuItem;
    private javax.swing.JMenuItem newJMenuItem;
    private javax.swing.JLabel populationJLabel;
    private javax.swing.JRadioButtonMenuItem populationJRadioButtonMenuItem;
    private javax.swing.JTextField populationJTextField;
    private javax.swing.JMenuItem printDishJMenuItem;
    private javax.swing.JMenuItem printJMenuItem;
    private javax.swing.JButton quitJButton;
    private javax.swing.JMenuItem searchJMenuItem;
    private javax.swing.JMenu sortJMenu;
    private javax.swing.ButtonGroup sortbuttonGroup;
    private javax.swing.JLabel titleJLabel;
    // End of variables declaration//GEN-END:variables
}
