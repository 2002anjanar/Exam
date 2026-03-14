package page;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ToolsQAPage {

    WebDriver driver;

    public ToolsQAPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Find all links
    @FindBy(tagName = "a")
    List<WebElement> links;

    // Link that opens new tab
    @FindBy(partialLinkText = "Selenium")
    WebElement seleniumTrainingLink;

    // Enroll button
    @FindBy(xpath = "//a[contains(text(),'Enroll')]")
    WebElement enrollButton;

    // Form fields
    @FindBy(name = "firstName")
    WebElement firstName;

    @FindBy(name = "lastName")
    WebElement lastName;

    @FindBy(name = "email")
    WebElement email;

    @FindBy(name = "mobile")
    WebElement mobile;

    // Count links and check broken
    public void countLinksAndCheckBroken() {

        System.out.println("Total Links: " + links.size());

        for (WebElement link : links) {

            String url = link.getAttribute("href");

            if (url == null || url.isEmpty()) continue;

            try {
                HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
                conn.setRequestMethod("HEAD");
                conn.connect();

                int code = conn.getResponseCode();

                if (code >= 400)
                    System.out.println(url + " ---- Broken Link");
                else
                    System.out.println(url + " ---- Valid Link");

            } catch (Exception e) {
                System.out.println(url + " ---- Error");
            }
        }
    }

    // Click link that opens new tab
    public void clickNewTabLink() {
        seleniumTrainingLink.click();
    }

    // Scroll and click Enroll button
    public void clickEnroll() {
        
        enrollButton.click();
    }

    // Fill form
    public void fillForm() {

        firstName.sendKeys("Anjana");
        lastName.sendKeys("R");
        email.sendKeys("anjana@test.com");
        mobile.sendKeys("9876543210");
    }
}