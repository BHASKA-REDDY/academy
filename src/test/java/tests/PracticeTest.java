package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.PracticePage;

public class PracticeTest extends BaseClass {

    @Test
    public void testAutomationPractice() {

        PracticePage page = new PracticePage(driver);

        // Validate text
        String text = page.getPracticeText();
        System.out.println(text);

        // Actions
        page.selectRadio();
        page.selectCountry();
        page.selectDropdown();
        page.selectCheckboxes();

        // Alert
        String alertText = page.handleAlert();
        System.out.println(alertText);

        // Table validation
        int sum = page.calculateSum();
        int total = page.getTotal();

        System.out.println("Sum: " + sum);
        System.out.println("Total: " + total);

        // Assertion
        Assert.assertEquals(sum, total);
    }
}