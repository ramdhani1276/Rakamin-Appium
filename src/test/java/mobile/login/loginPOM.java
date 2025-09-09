package mobile.login;

import io.appium.java_client.android.AndroidDriver;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

import mobile.pageObjects.dashboardPage;
import mobile.pageObjects.loginPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class loginPOM {
    private static final Logger log = LoggerFactory.getLogger(loginPOM.class);
    public static AndroidDriver driver;
    public static DesiredCapabilities capabilities;
    public static String baseUrl = "http://127.0.0.1:4723/wd/hub";

    @Test
    public void login_success() throws MalformedURLException {
        capabilities = new DesiredCapabilities();

        String appPath = System.getProperty("user.dir") + "/src/test/java/mobile/apk/kasirAja_311222.apk";
        File appFile = new File(appPath);
        System.out.println("App exists? " + appFile.exists());
        System.out.println("App path: " + appFile.getAbsolutePath());

        capabilities.setCapability("platformName", "Android"); // this stays without appium:
        capabilities.setCapability("appium:platformVersion", "16.0");
        capabilities.setCapability("appium:udid", "emulator-5554");
        capabilities.setCapability("appium:app", appFile.getAbsolutePath());
        capabilities.setCapability("appium:autoGrantPermissions", true);
        capabilities.setCapability("appium:autoAcceptAlerts", true);

        URL url = new URL(baseUrl);
        driver = new AndroidDriver(url, capabilities);
        //TIMEOUT
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(60));

        loginPage loginPage = new loginPage(driver);
        dashboardPage dashboardPage = new dashboardPage(driver);

        //GET ELEMENT & INPUT USERNAME
        loginPage.inputUsername("ttd-selenium@gmail.com");
        // GET ELEMENT & INPUT PASSWORD
        loginPage.inputPassword("ttd-selenium");
        //CLICK LOGIN BUTTON
        loginPage.clickLoginBtn();
        //ASSERT KASIR AJA TITLE ON DASHBOARD
        dashboardPage.assertDashboardPageTitle();

        driver.quit();
    }

    @Test
    public void failed_login() throws MalformedURLException{
        capabilities = new DesiredCapabilities();

        String appPath = System.getProperty("user.dir") + "/src/test/java/mobile/apk/kasirAja_311222.apk";
        File appFile = new File(appPath);
        System.out.println("App exists? " + appFile.exists());
        System.out.println("App path: " + appFile.getAbsolutePath());

        capabilities.setCapability("platformName", "Android"); // this stays without appium:
        capabilities.setCapability("appium:platformVersion", "16.0");
        capabilities.setCapability("appium:udid", "emulator-5554");
        capabilities.setCapability("appium:app", appFile.getAbsolutePath());
        capabilities.setCapability("appium:autoGrantPermissions", true);
        capabilities.setCapability("appium:autoAcceptAlerts", true);

        URL url = new URL(baseUrl);
        driver = new AndroidDriver(url, capabilities);
        //TIMEOUT
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(60));

        loginPage loginPage = new loginPage(driver);
        dashboardPage dashboardPage = new dashboardPage(driver);

        //GET ELEMENT & INPUT USERNAME
        loginPage.inputUsername("ttd-selenium@gmail.com");
        //GET ELEMENT & INPUT PASSWORD
        loginPage.inputPassword("12345");
        //Click Button Login
        loginPage.clickLoginBtn();
        //assert errot message kredensial salah
        loginPage.assertErrMsgFailedLogin();
    }
}
