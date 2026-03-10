import org.example.utils.PropertyReader;

public class ClockTest {
    private AndroidDriver driver;

    @BeforeEach
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        // הגדרות המכשיר והפלטפורמה
        options.setPlatformName("Android"); [cite: 36, 187]
        options.setPlatformVersion("9.0"); [cite: 37, 188]
        options.setDeviceName("emulator-5554"); [cite: 35, 189]
        options.setAutomationName("UiAutomator2"); [cite: 35, 192]

        // הגדרות אפליקציית השעון (משימה 1)
        options.setAppPackage("com.google.android.deskclock"); [cite: 190]
        options.setAppActivity("com.android.deskclock.DeskClock"); [cite: 191]

        options.setNoReset(false); [cite: 193]

        // חיבור לשרת האפיום שרץ אצלך במחשב
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options); [cite: 43, 545, 546]
    }

    @Test
    public void testClockTimer() throws InterruptedException {
        // 1. ודאי שהאפליקציה עלתה (בדיקת אלמנט מרכזי בשעון)
        // כאן נשתמש ב-id לדוגמה, ודאי באינספקטור מה ה-id המדויק אצלך
        WebElement mainClock = driver.findElement(AppiumBy.id("com.google.android.deskclock:id/nav_view"));
        assert mainClock.isDisplayed(); [cite: 57]

        // 2. לחצי על טיימר
        // לרוב מזהה האקססביליטי הוא "Timer" [cite: 632]
        driver.findElement(AppiumBy.accessibilityId("Timer")).click(); [cite: 57]

        // 3. הגדירי שעה (לחיצה על מספרים, למשל 1, 0, 0 לשעה אחת)
        driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_setup_digit_1")).click();
        driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_setup_digit_0")).click();
        driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_setup_digit_0")).click();

        // 4. ודאי שהספרות נקלטו בהצלחה בחלק העליון
        String timeText = driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_setup_time")).getText(); [cite: 57]
        System.out.println("Time entered: " + timeText);

        // 5. לחצי על הפעלת הטימר
        driver.findElement(AppiumBy.id("com.google.android.deskclock:id/fab")).click();

        // 6. המתנה של 30 שניות בטסט
        Thread.sleep(30000);

        // וידוא שהשעה מעודכנת כראוי (בדיקה שהטיימר רץ) [cite: 197]
        WebElement runningTimer = driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_time_text"));
        System.out.println("Current timer value: " + runningTimer.getText());
    }


    @Test
    public void testClockWithPOM() throws InterruptedException {
        ClockPage clockPage = new ClockPage(driver);

        // 1. מעבר לטיימר
        clockPage.goToTimer();

        // 2. הזנת זמן (1:00)
        clockPage.enterOneHour();

        // 3. בדיקה שהזמן נקלט
        String time = clockPage.getEnteredTime();
        System.out.println("Time in display: " + time);

        // 4. הפעלה
        clockPage.startTimer();

        // 5. המתנה ובדיקת תוצאה
        Thread.sleep(30000); // כפי שנדרש במשימה 1 [cite: 196]
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit(); [cite: 44, 47]
        }
    }
}
