package testcases.UI;

import Base.BaseUiTest;
import com.testautomation.steps.HomeSteps;
import com.testautomation.steps.ProductsSteps;
import jdk.jfr.Description;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Description("Case N7 - Search product and verify results")
public class case7_searchProduct extends BaseUiTest {

    HomeSteps homeSteps;
    ProductsSteps productsSteps;

    @BeforeMethod
    public void beforeMethod() {
        homeSteps = new HomeSteps(driver);
        productsSteps = new ProductsSteps(driver);
    }
    @Test(priority = 7)
    public void Search_Product() {

        homeSteps
                .navigateToHomePage()
                .pressProductsButton();

        productsSteps
                .assertProductsPageOpened()
                .searchForProduct("Blue Top")
                .assertSearchedProductsHeaderVisible()
                .assertProductVisibleInResults("Blue Top");
    }
}
