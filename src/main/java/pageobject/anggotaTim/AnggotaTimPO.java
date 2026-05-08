package pageobject.anggotaTim;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import utilities.PlaywrightHelpers;

public class AnggotaTimPO {
    private Page page;
    PlaywrightHelpers playwright;

    Locator btnTambahAnggotaTim;
    Locator inputNamaAnggota;
    Locator inputAlamatEmail;
    Locator inputKataSandi;
    Locator dropdownRole;
    Locator btnSimpan;
    Locator inputSearch;
    Locator btnConfirmDelete;

    public AnggotaTimPO(Page page) {
        this.page = page;
        playwright = new PlaywrightHelpers(page);

        btnTambahAnggotaTim = page.getByLabel("button-add-member");
        inputSearch = page.getByPlaceholder("Cari anggota atau agen AI");
        inputNamaAnggota = page.getByPlaceholder("Masukkan nama anggota anggota tim");
        inputAlamatEmail = page.getByPlaceholder("Masukkan Alamat email anggota tim");
        inputKataSandi = page.getByPlaceholder("Masukkan kata sandi anggota tim");
        dropdownRole = page.locator("//div[label[contains(text(), 'Peran Anggota')]]//button[@role='combobox']");
        btnSimpan = page.getByLabel("button-submit-member");
        btnConfirmDelete = page.getByLabel("button-delete-member-confirm");
    }

    public void goToSection(String sectionName) {
        playwright.clickOn(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(sectionName)));
    }

    public void clickTambahAnggotaTim() {
        playwright.clickOn(btnTambahAnggotaTim);
    }

    public void fillNamaAnggota(String text) {
        playwright.fill(inputNamaAnggota, text);
    }

    public void fillAlamatEmail(String text) {
        playwright.fill(inputAlamatEmail, text);
    }

    public void fillKataSandi(String text) {
        playwright.fill(inputKataSandi, text);
    }

    public void chooseRole(String role) {
        playwright.clickOn(dropdownRole);
        playwright.clickOn(page.getByLabel(role));
    }

    public void clickSimpan() {
        playwright.clickOn(btnSimpan);
    }

    public boolean isBtnSimpanDisabled() {
        return btnSimpan.isDisabled();
    }

    public boolean isKolomBoxVisible(String text) {
        return page.getByText(text).isVisible();
    }

    public void searchAccount(String name) {
        playwright.fill(inputSearch, name);
    }

    public void clickDeleteAccount(String name) {
//        playwright.clickOn(page.locator("//tr[td[contains(text(), '" + name + "')]]//button[@data-e2e-id='button-delete-member']"));]
        Locator delete = page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(name)).getByLabel("button-delete-member");
        playwright.clickOn(delete);
        playwright.waitForLocatorVisibleAndClickOn(btnConfirmDelete);
    }
}