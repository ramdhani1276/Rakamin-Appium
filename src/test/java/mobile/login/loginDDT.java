package mobile.login;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import io.appium.java_client.android.AndroidDriver;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;

public class loginDDT {
    public static AndroidDriver driver;
    public static DesiredCapabilities capabilities;
    public static String baseUrl = "http://127.0.0.1:4723/wd/hub";

    @Test
    public void login_mobile_ddt() {

        String csvDir = System.getProperty("user.dir") + "/src/test/data/test-data.csv";

        try (CSVReader reader = new CSVReader(new FileReader(csvDir))) {
            String[] nextLine;
            while ((nextLine = reader.readNext()) != null) {
                String email = nextLine[0]; // read column 1 for email
                String password = nextLine[1]; // read column 2 for password
                String status = nextLine[2]; // read column 3 for expected login status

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

                //OPEN APPS
                URL url = new URL(baseUrl);
                driver = new AndroidDriver(url, capabilities);
                driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(60));

                //Pengisian Form
                //GET ELEMENT & INPUT USERNAME
                driver.findElement(By.xpath("//androidx.drawerlayout.widget.DrawerLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.EditText")).sendKeys(email);
                // GET ELEMENT & INPUT PASSWORD
                driver.findElement(By.xpath("//androidx.drawerlayout.widget.DrawerLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.widget.EditText")).sendKeys(password);
                //CLICK LOGIN BUTTON
                driver.findElement(By.xpath("//android.widget.Button")).click();

                //Assertion
                if (status.equals("success")) { //Jika success
                    driver.findElement(By.xpath("//*[contains(@text, 'kasirAja')]")).isEnabled(); // assert kasirAja title on dashboard
                } else { //Jika failed
                    driver.findElement(By.xpath("//*[contains(@text, 'Kredendisal yang Anda berikan salah')]")).isDisplayed(); // assert error
                }
                System.out.println("Run " + status + " case");
            }
        } catch (CsvValidationException | IOException e){
            throw new RuntimeException(e);
        }
    }
}