package Project2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.JOptionPane;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
*<pre>
 * Class        CreateCountriesDB.java
 * Description  A class used to create the World Dish DB.
 * Platform     jdk 22; NetBeans IDE 18; MacOS
 * Course       CS 143
 * Hourse       1 hours and 9 minutes
 * Date         2/18/2025
  History Log   2/6/2025
 * @author	<i>Abigail Galung</i>
 * @version 	%1% %2%
 * @see     	javax.swing.JFrame
 * @see         java.awt.Toolkit
 *</pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class CreateCountriesDB implements MySQLConnection
{
    private static final String COUNTRY_TEXT_FILE = "src/CountriesData/Countries1.txt";
    private static ArrayList<Country> countries = new ArrayList();
    private Country myCountry = new Country();
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    *<pre>
     * Method       main()
     * Description  Reads data from external text file, creates the World Dish
     *              table.
     * @param       args are the command line strings
     * @author      <i>Abigail Galung</i>
     * Date         2/6/2025
     * History Log  
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static void main(String[] args) 
    {
        try
        {
            String tableName = "Countries1";
            //read from text file and fill ArrayList
            readFromTextFile(COUNTRY_TEXT_FILE);
            //Make connection to MySQL DB
            Connection con = DriverManager.getConnection(DB_URL, USER, PASS);            
            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            DatabaseMetaData dbm = con.getMetaData();
            ResultSet table;

            //Check to see if the tables already exist
            table = dbm.getTables(null, null, tableName, null);
            if(table.next())
            {
                //The table exists, so kill it so we can re-make it
                stmt.executeUpdate("DROP TABLE " + tableName);
                //return;
            }
            //Create table Countries1
            stmt.executeUpdate("CREATE TABLE " + tableName + " (Name" 
                    + " VARCHAR(40), Dish VARCHAR(40), Population DECIMAL (6,1)," 
                    + " Capital VARCHAR(50), Area DECIMAL (12,1), Currency VARCHAR(50), Link VARCHAR(100),"  
                    + " PRIMARY KEY (Name))");
            
            for(int i = 0; i < countries.size(); i++)
            {
                stmt.executeUpdate
                    ("INSERT INTO " + tableName + " VALUES('" 
                            + countries.get(i).getName() + "',"
                            + "'" + countries.get(i).getDish() + "',"
                            + countries.get(i).getPopulation() + "," 
                            + "'" + countries.get(i).getCapital() + "'," 
                            + countries.get(i).getArea() + "," 
                            + "'" + countries.get(i).getCurrency() + "',"
                            + "'" + countries.get(i).getLink() + "')"
                    );            
            }
            stmt.close();
            con.close();
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "SQL error",
                    "SQL Error!", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       readFromTextFile()
     * Description  Reads text file and creates an arraylist with countries.
     * Date:        2/6/2025
     * @author      <i>Abigail Galung</i>
     * @param       textFile String
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private static void readFromTextFile(String textFile)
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
                    tempCountry.setPopulation(Float.parseFloat(token.nextToken()));
                    tempCountry.setCapital(token.nextToken());
                    tempCountry.setArea(Float.parseFloat(token.nextToken()));
                    tempCountry.setCurrency(token.nextToken());
                    tempCountry.setLink(token.nextToken());
                }
                countries.add(tempCountry);   //Add country to the arraylist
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
}
