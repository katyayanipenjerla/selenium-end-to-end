package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GoToCart {

    WebDriver driver;

    public GoToCart(WebDriver driver) {
        this.driver = driver;
    }

    public void cart() {
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout"));
    }

    public void clickCheckout() {
        driver.findElement(By.id("checkout")).click();
    }
}
