import org.openqa.selenium.By;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;
import java.net.MalformedURLException;
import java.net.URL;

public class GoogleTest {

    @Test
    public void HomePageCheck() throws MalformedURLException {

        DesiredCapabilities capabilities = new DesiredCapabilities();

        capabilities.setBrowserName("chrome");

        capabilities.setPlatform(Platform.WINDOWS);

        WebDriver driver = new RemoteWebDriver(new URL("http://192.168.0.110:4444"),capabilities);

        driver.get("http://www.google.com");

        System.out.println(driver.getTitle());

        driver.findElement(By.name("q")).sendKeys("rahul shetty");

        driver.close();

    }

}
