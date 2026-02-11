package testcases.UI;

import Base.BaseUiTest;
import com.testautomation.steps.CartSteps;
import com.testautomation.steps.HomeSteps;
import com.testautomation.steps.ProductsSteps;
import jdk.jfr.Description;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Description("Case N5 - Open Products, add first product to cart, verify in cart")
public class case5_addToCart extends BaseUiTest {

    HomeSteps homeSteps;
    ProductsSteps productsSteps;
    CartSteps cartSteps;

    @BeforeMethod
    public void beforeMethod() {
        homeSteps = new HomeSteps(driver);
        productsSteps = new ProductsSteps(driver);
        cartSteps = new CartSteps(driver);
    }
    @Test(priority = 5)
    public void Add_Product_To_Cart() {

        homeSteps
                .navigateToHomePage()
                .goToProducts();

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
