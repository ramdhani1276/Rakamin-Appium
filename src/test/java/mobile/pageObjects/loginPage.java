package mobile.pageObjects;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class loginPage {
    AndroidDriver driver;

    //Construc Android driver
    public loginPage(AndroidDriver driver){
        this.driver = driver;
    }

    //Locator
    By usernameField = By.xpath("//androidx.drawerlayout.widget.DrawerLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.EditText");
    By passwordField = By.xpath("//androidx.drawerlayout.widget.DrawerLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.widget.EditText");
    By loginBtn = By.xpath("//android.widget.Button");
    By failedLoginErrMsg = By.xpath("//*[contains(@text, 'Kredendisal yang Anda berikan salah')]");

    //Method or Function to do the task
    public void inputUsername(String email){
        driver.findElement(usernameField).sendKeys(email);
    }

    public void inputPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginBtn(){
        driver.findElement(loginBtn).click();
    }

    public void assertErrMsgFailedLogin(){
        driver.findElement(failedLoginErrMsg).isDisplayed();
    }
}