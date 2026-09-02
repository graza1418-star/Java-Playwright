package base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import factory.BrowserFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    protected static final ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    protected static final ThreadLocal<Browser> browser = new ThreadLocal<>();
    protected static final ThreadLocal<BrowserContext> context = new ThreadLocal<>();
    protected static final ThreadLocal<Page> page = new ThreadLocal<>();

    @BeforeMethod
    public void setUp() {
        System.out.println("[SETUP] @BeforeMethod running on thread=" + Thread.currentThread().getName());
        initialize();
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("[TEARDOWN] thread=" + Thread.currentThread().getName());
        closeAll();
    }

    /** Lazy init — guarantees a page exists whenever a test asks for one. */
    public static Page getPage() {
        initialize();
        return page.get();
    }

    private static synchronized void initialize() {
        if (page.get() == null) {
            System.out.println("[INIT] creating Playwright/browser/context/page on thread="
                    + Thread.currentThread().getName());
            playwright.set(Playwright.create());
            browser.set(BrowserFactory.launch(playwright.get()));
            context.set(browser.get().newContext(new Browser.NewContextOptions()
                    .setViewportSize(1280, 720)));
            page.set(context.get().newPage());
            // Set increased timeouts for page navigation and actions
            page.get().setDefaultTimeout(60000); // 60 seconds
            page.get().setDefaultNavigationTimeout(60000); // 60 seconds
            System.out.println("[INIT] done, page=" + (page.get() != null));
        }
    }

    private static void closeAll() {
        if (context.get() != null) context.get().close();
        if (browser.get() != null) browser.get().close();
        if (playwright.get() != null) playwright.get().close();
        context.remove();
        browser.remove();
        playwright.remove();
        page.remove();
    }
}
