package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Checkout {

    WebDriver driver;

    public Checkout(WebDriver driver) {
        this.driver = driver;
    }

    public void fillDetails(String fn, String ln, String zipcode) {
        WebElement firstName = driver.findElement(By.id("first-name"));
        firstName.sendKeys(fn);

        WebElement lastName = driver.findElement(By.id("last-name"));
        lastName.sendKeys(ln);

        WebElement zip = driver.findElement(By.id("postal-code"));
        zip.sendKeys(zipcode);

        driver.findElement(By.id("continue")).click();
    }
}
