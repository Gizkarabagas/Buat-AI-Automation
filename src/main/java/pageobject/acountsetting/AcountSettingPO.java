package pageobject.acountsetting;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import utilities.PlaywrightHelpers;

public class AcountSettingPO {
    private Page page;
    PlaywrightHelpers playwright;

    Locator pengaturanAkun;
    Locator pengaturan;
    Locator privasiKeamanan;
    Locator btnSimpan;

    public AcountSettingPO(Page page ) {
        this.page = page;
        playwright = new PlaywrightHelpers(page);

        pengaturan = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("pengaturan"));
        pengaturanAkun = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Pengaturan Akun"));
        privasiKeamanan = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Privasi & Keamanan"));
        btnSimpan = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("simpan"));
    }

    /**
     * user click penganturan
     */
    public void pengaturan(){
        playwright.clickOn(pengaturan);
    }

    /**
     * user click pengaturan akun
     */
    public void accountSetting (){
        playwright.clickOn(pengaturanAkun);
    }

    /**
     * user click privasi & Keamanan
     */
    public void setPrivasiKeamanan(){
        playwright.clickOn(privasiKeamanan);
    }

    /**
     * set current password
     * @param text
     */
    public void setCurrentPassword(String text){
        Locator currentPassword = page.locator("input[name=\"currentPassword\"]");
        playwright.fill(currentPassword, text);
    }

    /**
     * set new password
     * @param text
     */
    public void setNewPassword(String text){
        Locator newPassword = page.locator("input[name=\"newPassword\"]");
        playwright.fill(newPassword, text);
    }

    public void setConfirmNewPassword(String text){
        Locator confirmNewPassword = page.locator("input[name=\"confirmPassword\"]");
        playwright.fill(confirmNewPassword, text);
    }

    /**
     * verfy success change password
     * @param text
     * @return
     */
    public String verifySuccessChangePassword(String text){
        playwright.clickOn(btnSimpan);
        Locator errorMessage = page.getByRole(AriaRole.MAIN).getByText(text);
        if (errorMessage.count() == 1) {
            return playwright.getText(errorMessage);
        } else {
            errorMessage = page.getByTitle(text);
            if (errorMessage.count() == 1) {
                return playwright.getText(errorMessage);
            } else {
                errorMessage = page.locator("p").filter(new Locator.FilterOptions().setHasText(text));
                if (errorMessage.count() == 1) {
                    return playwright.getText(errorMessage);
                } else {
                    errorMessage = page.locator("span").filter(new Locator.FilterOptions().setHasText(text));
                    return playwright.getText(errorMessage);
                }
            }
        }
    }

}
