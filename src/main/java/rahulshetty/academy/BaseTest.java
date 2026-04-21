package rahulshetty.academy;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	/*	driver.findElement(By.linkText("Home")).click();
		driver.getTitle();
		System.out.println(driver.getTitle()); */
		
	//verifying text on the button expected vs actual
		
		WebElement button= driver.findElement(By.xpath("//button[normalize-space()='Practice']"));
		String actualText = button.getText();
		System.out.println(actualText);
		
	//	driver.findElement(By.xpath("//button[.='Login']")).click();
		
		//radio button
		
	WebElement radio1=driver.findElement(By.cssSelector("input.radioButton[value$='radio1']"));
	WebElement radio2=driver.findElement(By.cssSelector("input.radioButton[value$='radio2']"));
	WebElement radio3=driver.findElement(By.cssSelector("input.radioButton[value$='radio3']"));	
	
		radio2.click();
		
		
		
		System.out.println("Radio1 selected? " + radio1.isSelected()); // false
		System.out.println("Radio2 selected? " + radio2.isSelected()); // true
		System.out.println("Radio3 selected? " + radio3.isSelected()); // false
		
		
	//Auto suggestive dropdown
		
		driver.findElement(By.id("autocomplete")).sendKeys("ind");
        List<WebElement> options = driver.findElements(By.cssSelector(".ui-menu-item"));
        
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase("India")) {
                option.click();
                break;
            }
        }
        
        //dropdown

        WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
        Select s = new Select(dropdown);
        s.selectByValue("option2");
    
    //checkbox 
    driver.findElement(By.id("checkBoxOption2")).click();
    driver.findElement(By.id("checkBoxOption3")).click();

    //Open and Close window 
  /*  driver.findElement(By.id("openwindow")).click();
    
    Set<String> handles = driver.getWindowHandles();
    Iterator<String> it = handles.iterator();

    String parent = it.next();
    String child = it.next();
    driver.switchTo().window(child);
    driver.close();   */
    
    //open and close new tab
/*    driver.findElement(By.id("opentab")).click();
    Set<String> handles = driver.getWindowHandles();
    Iterator<String> it = handles.iterator();

    String parent = it.next();
    String child = it.next();
    driver.switchTo().window(child);
    driver.close();  */
    
  /*  //handling alerts with ok button 
    driver.findElement(By.id("name")).sendKeys("Bhaskar");
    driver.findElement(By.id("alertbtn")).click();
    driver.switchTo().alert().getText();
    System.out.println(driver.switchTo().alert().getText());
    driver.switchTo().alert().accept();    */
    
    
    
    //alerts with cancel option 
    driver.findElement(By.id("name")).sendKeys("Bhaskar");
    driver.findElement(By.id("confirmbtn")).click();
    String alertText = driver.switchTo().alert().getText();
    System.out.println(alertText);
    driver.switchTo().alert().dismiss();
  
    /*
    //Web Table
    
    List<WebElement> rows = driver.findElements(By.xpath("//div[@class='left-align']//table[@id='product']/tbody/tr"));
    WebElement secondRow = rows.get(1);

    String instructor = secondRow.findElement(By.xpath("td[1]")).getText();
    String course = secondRow.findElement(By.xpath("td[2]")).getText();
    String price = secondRow.findElement(By.xpath("td[3]")).getText();

    System.out.println(instructor + "  " + course + "  " + price);   */
    
    
    
    //Table Data
    
    List<WebElement> rows = driver.findElements(By.xpath("//div[@class='right-align']//table/tbody/tr"));

    	int sum = 0;

    	for (WebElement row : rows) {

    	    String amountText = row.findElement(By.xpath("td[4]")).getText();
    	    int amount = Integer.parseInt(amountText);

    	    sum += amount;
    	}

    	// Get total text
    	String totalText = driver.findElement(By.xpath("//div[@class='totalAmount']")).getText();

    	// Extract number
    	String totalValue = totalText.split(":")[1].trim();
    	int total = Integer.parseInt(totalValue);

    	// Compare
    	System.out.println("Calculated Sum: " + sum);
    	System.out.println("Displayed Total: " + total);

    	if (sum == total) {
    	    System.out.println("Matched");
    	} else {
    	    System.out.println("Not Matched");
    	}
    }


   
}
	


