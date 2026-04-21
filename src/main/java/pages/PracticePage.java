package pages;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class PracticePage {

    WebDriver driver;

    public PracticePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //  Locators

    @FindBy(xpath = "//button[normalize-space()='Practice']")
    WebElement practiceButton;

    @FindBy(css = "input.radioButton[value$='radio2']")
    WebElement radio2;

    @FindBy(css = ".ui-menu-item")
    List<WebElement> options;

    @FindBy(id = "autocomplete")
    WebElement autocomplete;

    @FindBy(id = "dropdown-class-example")
    WebElement dropdown;

    @FindBy(id = "checkBoxOption2")
    WebElement checkbox2;

    @FindBy(id = "checkBoxOption3")
    WebElement checkbox3;

    @FindBy(id = "name")
    WebElement nameField;

    @FindBy(id = "confirmbtn")
    WebElement confirmBtn;

    @FindBy(xpath = "//div[@class='right-align']//table/tbody/tr")
    List<WebElement> rows;

    @FindBy(xpath = "//div[@class='totalAmount']")
    WebElement totalAmount;

    // 🔹 Methods

    public String getPracticeText() {
        return practiceButton.getText();
    }

    public void selectRadio() {
        radio2.click();
    }

    public void selectCountry() {
        autocomplete.sendKeys("ind");

        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase("India")) {
                option.click();
                break;
            }
        }
    }

    public void selectDropdown() {
        new org.openqa.selenium.support.ui.Select(dropdown).selectByValue("option2");
    }

    public void selectCheckboxes() {
        checkbox2.click();
        checkbox3.click();
    }

    public String handleAlert() {
        nameField.sendKeys("Bhaskar");
        confirmBtn.click();

        String text = driver.switchTo().alert().getText();
        driver.switchTo().alert().dismiss();

        return text;
    }

    public int calculateSum() {
        int sum = 0;

        for (WebElement row : rows) {
            int amount = Integer.parseInt(row.findElement(By.xpath("td[4]")).getText());
            sum += amount;
        }

        return sum;
    }

    public int getTotal() {
        String text = totalAmount.getText();
        return Integer.parseInt(text.split(":")[1].trim());
    }
}