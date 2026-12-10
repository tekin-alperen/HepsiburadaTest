import org.junit.Assume;
import org.junit.Test;

public class BaseTest {
    @Test
    public void userLoginCase() {
        // Credentials come from the environment, never from source control.
        String user = System.getenv("HB_USER");
        String password = System.getenv("HB_PASSWORD");
        Assume.assumeNotNull(user, password);

        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

        PageService pageService = new PageService();
        pageService.setup();
        pageService.baseUrlControl();
        pageService.loginClick();
        pageService.setMail(user);
        pageService.setPassword(password);
        pageService.accountLogin();
        pageService.assertLogin("Hiroli");
        pageService.setSearch("Satranç Takımı");
        pageService.firstSellerClick();
        pageService.addToCart();
        pageService.PopupWait();
        pageService.assertCart();
        pageService.getOneProductName();
        pageService.goBasket();
        pageService.goHome();
        pageService.returnSearch();
        pageService.secondSellerClick();
        pageService.addToCart();
        pageService.PopupWait();
        pageService.assertCart();
        pageService.getSecondProductName();
        pageService.goBasket();
        pageService.assertToProduct();
        pageService.closeDriver();

    }

    @Test
    public void nonUserLoginCase() {

        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

        PageService pageService = new PageService();
        pageService.setup();
        pageService.baseUrlControl();
        pageService.setSearch("Guaj boya");
        pageService.firstSellerClick();
        pageService.addToCart();
        pageService.PopupWait();
        pageService.assertCart();
        pageService.getOneProductName();
        pageService.goBasket();
        pageService.goHome();
        pageService.returnSearch();
        pageService.secondSellerClick();
        pageService.addToCart();
        pageService.PopupWait();
        pageService.assertCart();
        pageService.getSecondProductName();
        pageService.goBasket();
        pageService.assertToProduct();
        pageService.closeDriver();

    }

}
