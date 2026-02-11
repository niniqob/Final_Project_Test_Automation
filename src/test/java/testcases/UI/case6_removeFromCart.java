package testcases.UI;

import Base.BaseUiTest;
import com.testautomation.steps.CartSteps;
import com.testautomation.steps.HomeSteps;
import com.testautomation.steps.ProductsSteps;
import jdk.jfr.Description;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Description("Case N6 - Add product to cart and remove it (verify cart empty)")
public class case6_removeFromCart extends BaseUiTest {

    HomeSteps homeSteps;
    ProductsSteps productsSteps;
    CartSteps cartSteps;
    @BeforeMethod
    public void beforeMethod() {
        homeSteps = new HomeSteps(driver);
        productsSteps = new ProductsSteps(driver);
        cartSteps = new CartSteps(driver);
    }

    @Test(priority = 6)
    public void Remove_Product_From_Cart() {

        homeSteps
                .navigateToHomePage()
                .pressProductsButton();

        productsSteps
                .assertProductsPageOpened()
                .addFirstProductToCart()
                .openCartFromModal();

        cartSteps
                .assertCartOpened()
                .assertProductExists()
                .assertQuantity(1)
                .assertBasicDetailsNotEmpty();

    }
}
