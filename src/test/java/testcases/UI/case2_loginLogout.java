package testcases.UI;

import Base.BaseUiTest;
import com.github.javafaker.Faker;
import com.testautomation.steps.HomeSteps;
import com.testautomation.steps.LoginSteps;
import jdk.jfr.Description;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Description("Case N2 - Register -> Logout -> Login")
public class case2_loginLogout extends BaseUiTest {

    HomeSteps homeSteps;
    LoginSteps loginSteps;

    Faker faker;
    String username, email, password, firstname, lastname, address, state, city, zipcode, mobileNumber;

    @BeforeMethod
    public void beforeMethod() {
        homeSteps = new HomeSteps(driver);
        loginSteps = new LoginSteps(driver);

        faker = new Faker();
        email = faker.internet().emailAddress();
        username = faker.name().firstName();
        password = faker.internet().password(8, 12);

        firstname = faker.name().firstName();
        lastname = faker.name().lastName();
        address = faker.address().streetAddress();
        state = faker.address().state();
        city = faker.address().city();
        zipcode = faker.address().zipCode();
        mobileNumber = faker.phoneNumber().cellPhone();
    }

    @Test(priority = 2)
    public void Register_Logout_Login() {

        homeSteps
                .navigateToHomePage()
                .pressLoginButton();

        loginSteps
                .registerNewUser(username, email)
                .pressSignUp()
                .fillRegistrationData(password, firstname, lastname, address, state, city, zipcode, mobileNumber)
                .selectCountry("India")
                .submitRegistration()
                .pressContinue();

        homeSteps.assertLoggedIn();

        homeSteps.pressLogout();

        homeSteps
                .pressLoginButton();

        loginSteps
                .login(email, password)
                .pressLoginButton();
        homeSteps.assertLoggedIn();

    }
}
