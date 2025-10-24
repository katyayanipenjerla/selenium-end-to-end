
package Pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderSummary {

    WebDriver driver;

    public OrderSummary(WebDriver driver) {
        this.driver = driver;
    }

    public int getCartItemsCount() {
        return driver.findElements(By.className("cart_item")).size();
    }

    public boolean validateProductNamesPrice() {
        List<WebElement> items = driver.findElements(By.className("cart_item"));
        for (WebElement i : items) {
            String name = i.findElement(By.className("inventory_item_name")).getText();
            String price = i.findElement(By.className("inventory_item_price")).getText();

            if ((name.equalsIgnoreCase("Sauce Labs Backpack") && price.equals("$29.99")) ||
                (name.equalsIgnoreCase("Sauce Labs Bike Light") && price.equals("$9.99"))) {
                continue;
            } else {
                System.out.println("Product prices mismatch");
                return false;
            }
        }
        return true;
    }

    public boolean validateTotals() {
        String itemTotal = driver.findElement(By.className("summary_subtotal_label")).getText();
        String tax = driver.findElement(By.className("summary_tax_label")).getText();
        String total = driver.findElement(By.className("summary_total_label")).getText();

        if (itemTotal.equals("Item total: $39.98") && tax.equals("Tax: $3.20") && total.equals("Total: $43.18")) {
            return true;
        } else {
            System.out.println("Totals mismatch!");
            return false;
        }
    }

    public void finishOrder() {
        driver.findElement(By.id("finish")).click();
    }
}
