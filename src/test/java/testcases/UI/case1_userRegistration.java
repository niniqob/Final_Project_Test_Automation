package testcases.UI;
import Base.BaseUiTest;
import com.github.javafaker.Faker;
import com.testautomation.steps.HomeSteps;
import com.testautomation.steps.LoginSteps;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


@Description("Case N1 - User Registration Flow")
public class case1_userRegistration extends BaseUiTest {

    HomeSteps homePageSteps;
    LoginSteps loginPageSteps;

    Faker faker;
    String username, email, password, firstname, lastname, address, state, city, zipcode, mobileNumber;

    @BeforeMethod
    public void beforeMethod() {
        homePageSteps = new HomeSteps(driver);
        loginPageSteps = new LoginSteps(driver);

        faker = new Faker();
        email = faker.number().digit() +faker.internet().emailAddress();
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

    @Test(priority = 1)
    public void Register_User() {
        homePageSteps
                .navigateToHomePage()
                .pressLoginButton();

        loginPageSteps
                .registerNewUser(username, email)
                .pressSignUp()
                .fillRegistrationData(password, firstname, lastname, address, state, city, zipcode, mobileNumber)
                .selectCountry("India")
                .submitRegistration()
                .pressContinue();
        homePageSteps.assertLoggedIn();
    }
}
