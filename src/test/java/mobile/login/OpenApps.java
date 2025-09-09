package mobile.login;

import io.appium.java_client.android.AndroidDriver;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

public class OpenApps {
    public static AndroidDriver driver;
    public static DesiredCapabilities capabilities;
    public static String baseUrl = "http://127.0.0.1:4723/wd/hub";

    @Test
    public void testOpenApp() throws MalformedURLException {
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

        //GET ELEMENT & INPUT USERNAME
        driver.findElement(By.xpath("//androidx.drawerlayout.widget.DrawerLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.EditText")).sendKeys("tdd-selenium@gmail.com");
        // GET ELEMENT & INPUT PASSWORD
        driver.findElement(By.xpath("//androidx.drawerlayout.widget.DrawerLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.widget.EditText")).sendKeys("tdd-selenium");
        //CLICK LOGIN BUTTON
        driver.findElement(By.xpath("//android.widget.Button")).click();
        //ASSERT KASIR AJA TITLE ON DASHBOARD
        driver.findElement(By.xpath("//*[contains(@text, 'kasirAja')]")).isEnabled();

        driver.quit();
    }
}
