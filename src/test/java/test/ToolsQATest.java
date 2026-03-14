package test;

import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import page.ToolsQAPage;


public class ToolsQATest extends BaseTest {

    @Test
    public void testToolsQA() throws Exception {

        ToolsQAPage page = new ToolsQAPage(driver);

        // Count links and check broken
        page.countLinksAndCheckBroken();

        String parent = driver.getWindowHandle();

        // Click link opens new tab
        page.clickNewTabLink();

        Thread.sleep(3000);

        Set<String> windows = driver.getWindowHandles();

        for (String win : windows) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
            }
        }

        // Verify title
        Thread.sleep(2000); // Wait for page to load
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        Assert.assertTrue(title.toLowerCase().contains("selenium"));

        // Verify URL
        String url = driver.getCurrentUrl();
        System.out.println("Page URL: " + url);
        Assert.assertTrue(url.toLowerCase().contains("selenium"));

        // Switch back to parent
        driver.switchTo().window(parent);

        Thread.sleep(2000);
    }

        public void enrollTest() {
        // Click Enroll button
       // page.clickEnroll();

        //Thread.sleep(2000);

       
        
    }
}