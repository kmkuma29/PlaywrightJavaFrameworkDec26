package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class UIValidationsContinuedTest {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod(alwaysRun = true)
    public void setUp()
    {
        playwright= Playwright.create();
        browser =playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        page= browser.newPage();
        page.navigate("https://rahulshettyacademy.com/AutomationPractice/");
    }

    @Test(groups ={"smoke"})
    public void popupValidations()
    {
      assertThat(page.getByPlaceholder("Hide/Show Example")).isVisible();
      page.locator("#hide-textbox").click();
        assertThat(page.getByPlaceholder("Hide/Show Example")).isHidden();



        page.onDialog(dialog -> dialog.accept());

       // page.onDialog(Dialog::accept);
       page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Alert")).click();
        //page.locator("#alertbtn").click();
        page.waitForTimeout(3000);

        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Mouse Hover")).hover();
        page.waitForTimeout(3000);
        //page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("Top")).click();
        //page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("Learning paths")).click(); wrong as frame exist
        FrameLocator framePage = page.frameLocator("#courses-iframe");
        framePage.getByRole(AriaRole.LINK,new FrameLocator.GetByRoleOptions().setName("Learning paths")).click();
        String textCheck =  framePage.locator(".inner-box h1").textContent();
        System.out.println(textCheck);
    }

    @Test
    public void screenShotTest()
    {
       page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("pagescreenshot.png")));
      Locator displayedEditBox = page.getByPlaceholder("Hide/Show Example");
        displayedEditBox.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("editboxscreenshot.png")));
        page.locator("#hide-textbox").click();
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("pagePostscreenshot.png")));


    }

}
