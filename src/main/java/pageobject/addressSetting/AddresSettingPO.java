package pageobject.addressSetting;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import utilities.PlaywrightHelpers;

public class AddresSettingPO {
    private Page page;
    PlaywrightHelpers playwright;

    Locator pengaturan;
    Locator daftarAlamat;
    Locator btnTambahAlamat;
    Locator namatoko;
    Locator namaPenanggungJawab;
    Locator nomorPenanggungJawab;
    Locator provinsiKecamatan;
    Locator btnSimpan;
    Locator searchAddress;
    Locator btnDeleteAddress;
    Locator btnVerifHapus;

    public AddresSettingPO(Page page) {
        this.page = page;
        playwright = new PlaywrightHelpers(page);

        pengaturan = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("pengaturan"));
        daftarAlamat = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Daftar Alamat"));
        btnTambahAlamat = page.getByLabel("button-add-address", new Page.GetByLabelOptions().setExact(true));
        provinsiKecamatan = page.getByLabel("button-province-city");
        namatoko = page.getByPlaceholder("Masukkan nama toko anda");
        namaPenanggungJawab = page.getByPlaceholder("Masukkan nama Penanggung Jawab anda");
        nomorPenanggungJawab = page.getByPlaceholder("Masukkan Nomor HP Penanggung Jawab anda");
        btnSimpan = page.locator("//button[normalize-space()='Simpan']");
        searchAddress = page.getByPlaceholder("cari");
        btnDeleteAddress = page.locator("//button[@data-e2e-id='button-delete-address']");
        btnVerifHapus = page.getByLabel("button-delete-address-confirm");
    }

    /**
     * user click penganturan
     */
    public void pengaturan() {
        playwright.clickOn(pengaturan);
    }

    /**
     * user click daftar alamat
     */
    public void daftarAlamat() {
        playwright.clickOn(daftarAlamat);
    }

    /**
     * user click tambah alamat
     */
    public void tambahALamat() {
        playwright.clickOn(btnTambahAlamat);
    }

    /**
     * user set nama toko
     * @param text
     */
    public void setNameToko(String text) {
        playwright.fill(namatoko, text);
    }

    /**
     * user set nama penanggung jawab
     * @param text
     */

    public void setNamePenanggungJawab(String text) {
        playwright.fill(namaPenanggungJawab, text);
    }

    /**
     * user set nama provinsi kecamatan
     * @param text
     */
    public void setProvinsiKecamatan(String text) {
        playwright.clickOn(provinsiKecamatan);
        playwright.fill(page.locator("//input[@data-e2e-id='input-province-city']"), text);
        playwright.clickOn(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(text)));
    }

    /**
     * user set nomor penanggung jawab
     * @param text
     */
    public void setNameNomorPenanggungJawab(String text) {
        playwright.fill(nomorPenanggungJawab, text);
    }

    /**
     * user click button simpan
     */
    public void btnSimpan() {
        playwright.clickOn(btnSimpan);
    }

    /**
     * user fill text search address
     * @param text
     */
    public void searchAddress(String text) {
        playwright.fill(searchAddress, text);
    }

    /**
     * user click button delete address
     */
    public void deleteAddress() {
        playwright.clickOn(btnDeleteAddress);
        playwright.clickOn(btnVerifHapus);
    }

    /**
     * user verify message
     * @param expected
     * @return
     */
    // simple verify method used by steps: looks for exact text and checks visibility
    public boolean verifyMessage(String expected) {
        Locator messageLocator = page.getByText(expected, new Page.GetByTextOptions().setExact(true));
        return messageLocator.isVisible();
    }
}
