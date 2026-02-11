package testcases.UI;

import Base.BaseUiTest;
import com.testautomation.steps.HomeSteps;
import com.testautomation.steps.ProductsSteps;
import com.testautomation.steps.ProductDetailsSteps;
import org.testng.annotations.Test;

public class case8_ProductDetails extends BaseUiTest {

    @Test
    public void verify_Product_Details_Page() {

        new HomeSteps(driver)
                .navigateToHomePage()
                .pressProductsButton();

        new ProductsSteps(driver)
                .assertProductsPageOpened()
                .verifyProductsListIsVisible()
                .openFirstProductDetails();

        new ProductDetailsSteps(driver)
                .assertDetailsPageOpened()
                .assertAllDetailsVisible();
    }
}
