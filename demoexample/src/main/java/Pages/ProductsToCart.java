package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductsToCart {

    WebDriver driver;

    public ProductsToCart(WebDriver driver) {
        this.driver = driver;
    }

    public void addProducts() {
        WebElement product1 = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        product1.click();

        WebElement product2 = driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
        product2.click();
    }
}