package steps.AddressSetting;

import com.microsoft.playwright.Page;
import config.playwright.context.ActiveContext;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageobject.addressSetting.AddresSettingPO;

import java.util.List;

public class AddresSetting {
    Page page = ActiveContext.getActivePage();
    AddresSettingPO addressSetting = new AddresSettingPO(page);


    @And("user go to address setting page")
    public void userGoToAddressSettingPage() {
        addressSetting.pengaturan();
        addressSetting.daftarAlamat();
    }

    @And("user click tambah alamat")
    public void userClickTambahAlamat() {
        addressSetting.tambahALamat();
    }

    @And("user fill nama toko with {string}")
    public void userFillNamaTokoWith(String text) {
        addressSetting.setNameToko(text);
    }

    @And("user fill nama penanggung jawab with {string}")
    public void userFillNamaPenanggungJawabWith(String text) {
        addressSetting.setNamePenanggungJawab(text);
    }

    @And("user fill nomor telepon with {string}")
    public void userFillNomorTeleponWith(String text) {
        addressSetting.setNameNomorPenanggungJawab(text);
    }

    @And("user choose kecamatan provinsi with {string}")
    public void userChooseKecamatanProvinsiWith(String text) {
        addressSetting.setProvinsiKecamatan(text);
    }

    @Then("user click Simpan")
    public void userClickSimpan() {
        addressSetting.btnSimpan();
    }

    @And("user search address with {string}")
    public void userSearchAddressWith(String text) {
        addressSetting.searchAddress(text);}

    @And("user click delete address")
    public void userClickDeleteAddress() {
        addressSetting.deleteAddress();
    }

    @Then("user verify warning message {string}")
    public void userVerifyWarningMessage(String expectedMessage) {
        boolean visible = addressSetting.verifyMessage(expectedMessage);
        Assert.assertTrue(visible, "Pesan validasi tidak terlihat: " + expectedMessage);
    }
}
