package seleniumBasics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Theory {

/*  Q => How do you open Chrome Browser ?

	Ans => By using WebDriverManager class, i will create the object of ChromeDriver
	class with the reference of WebDriver Interface..

	Syntax is written below ....

        public static void main(String[] args) throws InterruptedException
        {
//            WebDriverManager.chromedriver().setup();

            WebDriver driver=new ChromeDriver();  // open the chrome browser

            // Here we have created object of ChromeDriver class with reference of
            // WebDriver interface.ChromeDriver class will implements the methods of
            // WebDriver interface.

//	    ChromeDriver driver=new ChromeDriver();

            // Here we have created object of ChromeDriver class with reference of
            // ChromeDriver class.ChromeDriver will extends the methods of ChromeDriver
            // class.

        }

	SELENIUM ARCHITECTURE =>
1. After you write test scripts, the complete selenium code(client) which we have written
   will be converted to JSON format (JavaScript Object Notation).
2. Generated JSON is sent to browser driver(Server) HTTP protocol.(Each browser contains a
   separate browser driver).
3. Browsers driver communicates with its respective browser and executes the command.
4. Browser drivers receives responses back from the real browser and its sends to JSON response
   back to the client.


          Explaination of WebDriver driver-new ChromeDriver();

                                SEARCH CONTEXT     => Interface
                                    || (extends)
                                  WEBDRIVER        => Interface
                                    || (implem)
                               REMOTE WEBDRIVER    => class
                              |    |    |      |
                          Chrome  IE  Firefox  safari  => SubClasses


1. Search context is a super most interface which contains abstract methods & inherited to
   webdriver.
2. Web driver is an interface which contains abstract method of search context and its own abstract
   methods.
3. All the abstract methods are overridden or implemented in selenium remote webdriver class.
4. Selenium remote web driver-it is class which implements all the abstract methods of both
   interface search context and web driver ,jS, TakeScrshot interface.
5. Selenium remote driver class is extended to browsers such as Firefox, internet explorer,
   chrome…..etc.
6. To run application in multiple browsers (C.T) i.e writing test script by using single browser but
   run the same script in multiple browser we need to use runtime polymorphism by using up
*/


}
