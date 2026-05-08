package steps.AccountSetting;

import com.microsoft.playwright.Page;
import config.playwright.context.ActiveContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageobject.acountsetting.AcountSettingPO;

public class ChangePassword {
    Page page = ActiveContext.getActivePage();
    AcountSettingPO accountSetting = new AcountSettingPO(page);

    @And("user go to section account setting")
    public void userGoToSectionAccountSetting() {
        accountSetting.pengaturan();
        accountSetting.accountSetting();
    }

    @And("user click privasi & keamanan")
    public void userClickPrivasiKeamanan() {
        accountSetting.setPrivasiKeamanan();
    }

    @And("user fill current password with {string}")
    public void userFillCurrentPasswordWith(String text) {
        accountSetting.setCurrentPassword(text);
    }

    @And("user fill new password with {string}")
    public void userFillNewPasswordWith(String text) {
        accountSetting.setNewPassword(text);
    }

    @And("user fill confirm new password with {string}")
    public void userFillConfirmNewPasswordWith(String text) {
        accountSetting.setConfirmNewPassword(text);
    }

    @Then("user click ganti password {string}")
    public void userClickGantiPassword(String text) {
        accountSetting.verifySuccessChangePassword(text);
    }
}
