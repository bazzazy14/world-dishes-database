package Project2;

import java.util.Objects;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * File Name    Country.java
 * Description  A class that represents a country with details about its dish,
 *              population, capital, area, and currency. This class includes
 *              constructors, setters, getters, and methods for comparing and
 *              displaying country information. It implements the Comparable 
 *              interface to enable sorting based on population.
 * Project      World Dishes Database
 * File         Country.java
 * Platform     jdk 22; NetBeans IDE 18; MacOS
 * Course       CS 143, Edmonds College
 * Hours        1 hours and 45 minutes
 * Date         1/26/2025
 * History log  
 * @author	<i>Abigail Galung</i>
 * @version 	%1% %5%
 * @see     	javax.swing.JFrame
 * @see         java.util.ArrayList
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class Country implements Comparable<Country>
{
    private String name;
    private String dish;
    private double population;
    private String capital;
    private double area;
    private String currency;
    private String link;
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  Country()-default constructor
     * Description  Creates default (empty) data.
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Country()
    {
        this.name = "";
        this.dish = "";
        this.population = 0.0;
        this.capital = "";
        this.area = 0.0;
        this.currency = "";
        this.link = "";
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  Country()-overloaded constructor
     * Description  Assigs parameters to instance variables
     * @param       name String
     * @param       dish String
     * @param       population double
     * @param       capital String
     * @param       area double
     * @param       currency String
     * @param       link String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Country(String name, String dish, double population, String capital, 
            double area, String currency, String link) 
    {
        this.name = name;
        this.dish = dish;
        this.population = population;
        this.capital = capital;
        this.area = area;
        this.currency = currency;
        this.link = link;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  Country()-copy constructor
     * Description  Assigs parameters from another Country.
     * @param       other Country
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Country(Country other) 
    {
        this.name = other.name;
        this.dish = other.dish;
        this.population = other.population;
        this.capital = other.capital;
        this.area = other.area;
        this.currency = other.currency;
        this.link = other.link;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       getName()
     * Description  Getter method to return name of country.
     * @return      name String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getName() 
    {
        return name;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       setName()
     * Description  Setter method to set a country name
     * @param       name String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setName(String name) 
    {
        this.name = name;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       getDish()
     * Description  Getter method to return name of dish.
     * @return      dish String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getDish() 
    {
        return dish;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       setDish()
     * Description  Setter method to set a dish name
     * @param       dish String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setDish(String dish) 
    {
        this.dish = dish;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       getPopulation()
     * Description  Getter method to return population.
     * @return      population double
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public double getPopulation() 
    {
        return population;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       setPopulation()
     * Description  Setter method to set population 
     * @param       population double
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setPopulation(double population) 
    {
        this.population = population;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       getCapital()
     * Description  Getter method to return name of capital.
     * @return      capital String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getCapital() 
    {
        return capital;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       setCapital()
     * Description  Setter method to set capital 
     * @param       capital String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setCapital(String capital) 
    {
        this.capital = capital;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       getArea()
     * Description  Getter method to return area.
     * @return      area double
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public double getArea() 
    {
        return area;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       setArea()
     * Description  Setter method to set area 
     * @param       area double
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setArea(double area) 
    {
        this.area = area;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       getCurrency()
     * Description  Getter method to return currency.
     * @return      currency String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getCurrency() 
    {
        return currency;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       setCurrency()
     * Description  Setter method to set currency 
     * @param       currency String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setCurrency(String currency) 
    {
        this.currency = currency;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       getLink()
     * Description  Getter method to return link.
     * @return      link String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getLink() 
    {
        return link;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       setLink()
     * Description  Setter method to set link 
     * @param       link String
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log 
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setLink(String link) 
    {
        this.link = link;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * Method       toString()
     * Description  Overriden toString() method to display a Country object.
     * @author      <i>Abigail Galung</i>
     * @return      Country name, Dish name, population, capital, area, currency
     * Date         1/26/2025
     * History Log  
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/     
    @Override
    public String toString() 
    {
        return name + "," + dish + "," + population + "," + capital + ","
                + area + "," + currency + "," + link;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       equals()
     * Description  Overridden method to check equality between country.
     * @return      true or flase boolean
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/    
    @Override
    public boolean equals(Object obj) 
    {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Country country = (Country) obj;
        return Double.compare(country.population, population) == 0 &&
               Double.compare(country.area, area) == 0 &&
               Objects.equals(name, country.name) &&
               Objects.equals(dish, country.dish) &&
               Objects.equals(capital, country.capital) &&
               Objects.equals(currency, country.currency) &&
               Objects.equals(link, country.link);
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  compareTo()
     * Description  Required method to compare population.
     * @param       other Country
     * @author      <i>Abigail Galung</i>
     * Date         1/26/2025
     * History Log  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public int compareTo(Country other) 
    {
        return Double.compare(this.population, other.population);
    }
            
}
