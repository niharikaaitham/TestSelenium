package wait;

public class TheoryImplicitWait {
    /*
    2. Implicit Wait
Implicit wait is applied globally to the entire web page.
Key Points
Applicable for all elements on the page
Selenium waits until the element is found
Once the element is located, Selenium continues execution immediately
Parameter
Time duration (seconds)
Syntax
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
Example
If the wait time is 100 seconds and the page loads in 20 seconds:
Selenium will continue execution immediately after 20 seconds
Remaining 80 seconds are ignored
Advantages
Easy to implement
Reduces NoSuchElementException
Disadvantages
Applied globally
Less flexible

     */
}
