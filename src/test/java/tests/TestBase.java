package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestBase    {

    Playwright playwright;
    Browser browser;
    Page page;
    String base_Url;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws IOException {
        Properties prop =new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);
        //mvn test -PSmoke -Dbrowser=chrome -Denv=qa
        //mvn test -PFramework -Dbrowser=chrome -Denv=dev
        String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("browser");
        String envName = System.getProperty("env")!=null ? System.getProperty("env") :prop.getProperty("env");
        //String browserName = prop.getProperty("browser");



        playwright = Playwright.create();
        if("firefox".equals(browserName))
        {
             browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setChannel("firefox").setHeadless(false));
        } else if ("safari".equals(browserName)) {
         browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
            
        }
        else
        {
           // browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
             browser = playwright.chromium().launch();
        }
        // https://eventhub.rahulshettyacademy.com/login



        // Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        // Browser browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        page = browser.newPage();
        page.setDefaultTimeout(8000);
        base_Url= prop.getProperty(envName +".base_url");
        page.navigate(base_Url);
       // action like click ,fill wait
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);

    }
}
