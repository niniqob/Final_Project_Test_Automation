package testcases.UI;

import Base.BaseUiTest;
import com.testautomation.steps.HomeSteps;
import com.testautomation.steps.LoginSteps;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Description("Case N4 - Login with valid credentials and Logout")
public class case4_loginLogout extends BaseUiTest {

    HomeSteps homeSteps;
    LoginSteps loginSteps;
    private final String validEmail = "niniqob@test.com";
    private final String validPassword = "niniqob123";

    @BeforeMethod
    public void beforeMethod() {
        driver.manage().deleteAllCookies();
        homeSteps = new HomeSteps(driver);
        loginSteps = new LoginSteps(driver);
    }
    @Test(priority = 4)
    public void Login_And_Logout() {

        homeSteps
                .navigateToHomePage()
                .pressLoginButton();

        loginSteps
                .login(validEmail, validPassword)
                .pressLoginButton();


        homeSteps
                .assertLoggedIn()
                .pressLogout()
                .assertLoggedOut();

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "Expected to be redirected to /login after logout, but URL is: " + driver.getCurrentUrl());
    }
}
