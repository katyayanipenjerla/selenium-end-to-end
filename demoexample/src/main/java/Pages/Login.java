package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Login {

    WebDriver driver;

    public Login(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {
        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys(user);

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys(pass);

        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();
    }

    public boolean isLoginSuccessful() {
    	
        try {
            WebElement errorMessage = driver.findElement(By.cssSelector("h3[data-test='error']"));
            System.out.println("Login failed: " + errorMessage.getText());
            return false;
        } catch (Exception e) {
            return true;
        }
    }

    public boolean verifyLogin() {
        return driver.getTitle().contains("Swag Labs");
    }
}
