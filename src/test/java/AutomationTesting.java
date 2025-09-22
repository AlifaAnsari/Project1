import Page.LoginPage;
import Util.Util;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.io.IOException;

public class AutomationTesting {


    @BeforeSuite
    public void init() throws IOException {
        Util.launchBrowser(Util.readProterties("url"));
        Util.driver.manage().window().maximize();
    }

    @AfterSuite
    public void shutDown() throws IOException {
        Util.closedBrowser();
    }


    @Test
    public void test() throws IOException, InterruptedException {
    LoginPage loginPage = new LoginPage();
    loginPage.loginToTheApplication("Shifali Ansari","India_123098");
    Thread.sleep(4000);






}}
