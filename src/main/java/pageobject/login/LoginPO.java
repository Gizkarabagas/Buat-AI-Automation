package pageobject.login;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import utilities.PlaywrightHelpers;


public class LoginPO {
    private Page page;
    PlaywrightHelpers playwright;
    Locator userNamePlaceholder;
    Locator passwordPlacehoder;
    Locator loginButton;
    Locator errorMessageLogin;
    Locator settingAccount;
    Locator logout;
    Locator daftar;
    Locator lupaKataSandi;

    public LoginPO(Page page) {
        this.page = page;
        playwright = new PlaywrightHelpers(page);

        userNamePlaceholder = page.getByPlaceholder("Masukkan Email anda");
        passwordPlacehoder = page.getByPlaceholder("Masukkan kata sandi anda");
        loginButton =  page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Masuk"));
        errorMessageLogin = page.locator("[data-test='error']");
        settingAccount = page.locator("#logout-button-trigger");
        logout = page.getByText("Keluar");
        daftar = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("daftar"));
        lupaKataSandi = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("lupa kata sandi"));
    }

    /**
     * Fill username
     */
    public void fillusername(String text){
        playwright.fill(userNamePlaceholder, text);

    }

    /**
     * clear email
     * @param text
     */
    public void clearuserName(String text){
        playwright.clearText(userNamePlaceholder);
    }

    /**
     * clear password
     */
    public void clearpassword(String password){
        playwright.clearText(passwordPlacehoder);
    }

    /**
     * Fill password
     */
    public void fillpassword(String text){
        playwright.fill(passwordPlacehoder, text);
    }

    /**
     * get credential
     * @param text
     * @return
     */
    public String credential(String text){
        playwright.waitTillLocatorIsVisible(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(text)));
       return playwright.getText(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(text)));
    }

    /**
     * Get URL
     * @return url is equal
     */
    public String getURL() {
        return page.url();
    }


    /**
     * Click login button
     */
    public void clickbuttonlogin(){
        playwright.clickOn(loginButton);
    }

    /**
     * verify error message login
     */
    public String verifyerrormessage(String text){
        return playwright.getText(
                page.getByText(text, new Page.GetByTextOptions().setExact(true))
        );
    }

    /**
     *click logout button
     */
    public void clickButtonLogout(){
        playwright.clickOn(settingAccount);
        playwright.clickOn(logout);
    }

    /**
     * click button daftr
     */
    public void daftar(){
        playwright.clickOn(daftar);
    }

    /**
     * click button lupa kata sandi
     */
    public void lupaKatasandi(){
        playwright.clickOn(lupaKataSandi);
    }
}
