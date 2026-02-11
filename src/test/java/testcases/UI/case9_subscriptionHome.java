package testcases.UI;

import Base.BaseUiTest;
import com.testautomation.steps.HomeSteps;
import com.testautomation.steps.SubscriptionSteps;
import jdk.jfr.Description;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Description("Case N9 - Verify Subscription in Home Page")
public class case9_subscriptionHome extends BaseUiTest {

    HomeSteps homeSteps;
    SubscriptionSteps subscriptionSteps;

    @BeforeMethod
    public void beforeMethod() {
        homeSteps = new HomeSteps(driver);
        subscriptionSteps = new SubscriptionSteps(driver);
    }

    @Test(priority = 9)
    public void Verify_Subscription_In_Home_Page() {

        String email = "niniqob" + System.currentTimeMillis() + "@test.com";

        homeSteps
                .navigateToHomePage();

        subscriptionSteps
                .scrollToSubscription()
                .subscribe(email)
                .assertSubscribedSuccessfully();
    }
}
