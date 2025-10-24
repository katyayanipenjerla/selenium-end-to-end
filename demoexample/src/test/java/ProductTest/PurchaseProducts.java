package ProductTest;

import Selenium.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Pages.*;
import Utils.ExcelData;

public class PurchaseProducts extends BaseTest {

    @DataProvider(name = "excelData")
    public Object[][] readSheet() throws Exception {
        ExcelData excel = new ExcelData(System.getProperty("user.dir") + "/testdata/ExcelData.xlsx");
        return excel.readSheet("login");
    }

    @Test(dataProvider = "excelData")
    public void purchaseFlow(String user, String pass, String fn, String ln, String zip) throws Exception {

        Login log = new Login(driver);
        log.login(user, pass);
        Assert.assertTrue(log.isLoginSuccessful(), "Login failed! Check credentials.");
        Assert.assertTrue(log.verifyLogin(), "Not at product page");

        ProductsToCart product = new ProductsToCart(driver);
        product.addProducts();

        GoToCart cart = new GoToCart(driver);
        cart.cart();
        cart.clickCheckout();

        Checkout checkout = new Checkout(driver);
        checkout.fillDetails(fn, ln, zip);

        OrderSummary order = new OrderSummary(driver);
        Assert.assertTrue(order.validateProductNamesPrice(), "Product prices validation failed");
        Assert.assertTrue(order.validateTotals(), "Order totals validation failed");
        Assert.assertEquals(order.getCartItemsCount(), 2, "Cart item count mismatch");
        order.finishOrder();

        ConfirmationPage confirm = new ConfirmationPage(driver);
        String text = confirm.getConfirmationText();
        Assert.assertTrue(text.equalsIgnoreCase("THANK YOU FOR YOUR ORDER!"), "Order confirmation mismatch");

        Logout out = new Logout(driver);
        out.logout();
    }
}
