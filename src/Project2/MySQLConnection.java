package Project2;
/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class        MySQLConnection.java
 * Description  An interface representing the connections constants needed for
 *              the World Dishes Database.
 * Environment  MacOS, jdk 22, Netbeans 18
 * Course       CS 143
 * Hours        17 minutes
 * Date         2/18/2025
 * History log  2/6/2025
 * @author      <i>Abigail Galung</i>
 * @version     %1% %2%
 * @see         javax.swing.JFrame
 * @see         java.awt.Toolkit
 *</pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public interface MySQLConnection 
{
    public static final String DB_URL = "jdbc:mysql://localhost:3306/worldish";
    public static final String USER = "root";
    public static final String PASS = "grade3nusa01";
    public static final String MYSQL_DRIVER = "com.mysql.cj.jdbc.Driver";
}
