package testcases.UI;

import Base.BaseUiTest;
import com.testautomation.steps.HomeSteps;
import com.testautomation.steps.LoginSteps;
import jdk.jfr.Description;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Description("Case N3 - Login with invalid credentials")
public class case3_invalidLogin extends BaseUiTest {

    HomeSteps homeSteps;
    LoginSteps loginSteps;
    @BeforeMethod
    public void beforeMethod() {
        homeSteps = new HomeSteps(driver);
        loginSteps = new LoginSteps(driver);
    }

    @Test(priority = 3)
    public void Invalid_Login() {
        homeSteps
                .navigateToHomePage()
                .pressLoginButton();

        loginSteps
                .login("araswori@test.com", "paroli123")
                .pressLoginButton()
                .assertLoginError();
    }
}
