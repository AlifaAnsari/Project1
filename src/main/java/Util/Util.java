package Util;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class Util {
    public static WebDriver driver;

    public static void launchBrowser(String url){
        driver = new ChromeDriver();
        driver.get(url);
    }

    public static void closedBrowser(){
      driver.close();
    }


    public static void waitToPresenceTheElement(WebElement element,int time){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public static String readProterties(String key) throws IOException {
            FileInputStream fis = null;
            Properties prop = null;
            try {
                fis = new FileInputStream("C:\\Users\\hp\\OneDrive\\Desktop\\Project\\src\\main\\java\\files\\data.properties");
                prop = new Properties();
                prop.load(fis);
            } catch(FileNotFoundException fnfe) {
                fnfe.printStackTrace();
            } catch(IOException ioe) {
                ioe.printStackTrace();
            } finally {
                fis.close();
            }
            return prop.getProperty(key);
        }
        }


