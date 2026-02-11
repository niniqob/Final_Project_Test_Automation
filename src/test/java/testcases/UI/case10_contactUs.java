package testcases.UI;

import Base.BaseUiTest;
import com.testautomation.steps.ContactSteps;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;

public class case10_contactUs   extends BaseUiTest {
    @Test(priority = 10)
    public void Submit_Contact_Us_Form_With_File() throws Exception {

        Path tempFile = Files.createTempFile("contact_upload_", ".txt");
        Files.writeString(tempFile, "Hello from Selenium automation test!");

        String unique = String.valueOf(System.currentTimeMillis());
        String name = "Nini " + unique;
        String email = "nini" + unique + "@example.com";
        String subject = "Automation Contact Test";
        String message = "This message is submitted by automated UI test (TestNG + Selenium + Allure).";
        ContactSteps contactSteps = new ContactSteps(driver);

        contactSteps
                .openContactUs()
                .assertContactUsOpened()
                .fillForm(name, email, subject, message)
                .uploadFile(tempFile.toAbsolutePath().toString())
                .submitAndAcceptAlert()
                .assertSuccessMessage("Success")
                .clickHomeAndAssert();
    }
}
