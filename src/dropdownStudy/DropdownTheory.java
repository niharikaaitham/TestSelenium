package dropdownStudy;

public class DropdownTheory {
    /*
    A dropdown (list box) is a web element that allows users to select one or more options from a list.
 👉 In Selenium, dropdowns are handled using the Select class.
Step-by-Step Process
Step 1: Locate the Dropdown Element
Identify the dropdown and store it in a reference variable.
WebElement states = driver.findElement(By.xpath("//select[@name='States']"));

Step 2: Create Select Class Object
Pass the WebElement to the Select class constructor.
Select s = new Select(states);

Step 3: Select Values from Dropdown
You can select options using the following methods:
selectByVisibleText(String text)


Selects option based on visible text
s.selectByVisibleText("Maharashtra");
selectByIndex(int index)


Selects option based on index (starts from 0)
s.selectByIndex(2);
selectByValue(String value)


Selects option using value attribute
s.selectByValue("MH");

Important Notes
Select class is part of Selenium WebDriver (org.openqa.selenium.support.ui.Select)
Works only with <select> tag dropdowns
For custom dropdowns (non-select), use click actions instead


     */
}
