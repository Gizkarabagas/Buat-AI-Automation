package steps.AnggotaTim;

import com.microsoft.playwright.Page;
import config.playwright.context.ActiveContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageobject.anggotaTim.AnggotaTimPO;

public class AnggotaTimSteps {
    Page page = ActiveContext.getActivePage();
    AnggotaTimPO anggotaTim = new AnggotaTimPO(page);

    @And("user go to section {string}")
    public void userGoToSection(String sectionName) {
        anggotaTim.goToSection(sectionName);
    }

    @And("user click tambah anggota tim")
    public void userClickTambahAnggotaTim() {
        anggotaTim.clickTambahAnggotaTim();
    }

    @And("user fill name nama anggota {string}")
    public void userFillNamaAnggota(String text) {
        anggotaTim.fillNamaAnggota(text);
    }

    @And("user fill name alamat email {string}")
    public void userFillAlamatEmail(String text) {
        anggotaTim.fillAlamatEmail(text);
    }

    @And("user fill kata sandi {string}")
    public void userFillKataSandi(String text) {
        anggotaTim.fillKataSandi(text);
    }

    @And("user choose role {string}")
    public void userChooseRole(String role) {
        anggotaTim.chooseRole(role);
    }

    @Then("user click simpan")
    public void userClickSimpan() {
        anggotaTim.clickSimpan();
    }

    @Then("user verify button simpan disable")
    public void userVerifyButtonSimpanDisable() {
        Assert.assertTrue(anggotaTim.isBtnSimpanDisabled());
    }

    @Then("user verify colom box {string}")
    public void userVerifyKolomBox(String text) {
        Assert.assertTrue(anggotaTim.isKolomBoxVisible(text));
    }

    @And("user search account {string}")
    public void userSearchAccount(String name) {
        anggotaTim.searchAccount(name);
    }

    @And("user click delete account {string}")
    public void userClickDeleteAccount(String name) {
        anggotaTim.clickDeleteAccount(name);
    }
}