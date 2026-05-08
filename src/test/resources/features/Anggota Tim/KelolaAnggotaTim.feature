
Feature: Kelola Anggota Tim


  Scenario: user tambah anggota tim dengan valid data
    Given user visit buatAi
    When user login with credential
      |username           | password    |
      |AtBuatAi@gmail.com | qwerty123   |
    And user go to section "Kelola Anggota Tim"
    And user click tambah anggota tim
    And user fill name nama anggota "jasuke Automation"
    And user fill name alamat email "jasukeAT@gmail.com"
    And user fill kata sandi "Qwerty123"
    And user choose role "Customer Service"
    Then user click simpan
    Then user verify "tambah anggota berhasil"

  Scenario: user tambah anggota tim dengan nama kosong
    Given user visit buatAi
    And user go to section "Kelola Anggota Tim"
    And user click tambah anggota tim
    And user fill name nama anggota ""
    And user fill name alamat email "jasukeAT@gmail.com"
    And user fill kata sandi "Qwerty123"
    And user choose role "Customer Service"
    Then user verify button simpan disable

  Scenario: user tambah anggota tim dengan email kosong
    Given user visit buatAi
    And user go to section "Kelola Anggota Tim"
    And user click tambah anggota tim
    And user fill name nama anggota "jasuke Automation"
    And user fill name alamat email ""
    And user fill kata sandi "Qwerty123"
    And user choose role "Customer Service"
    Then user verify button simpan disable


  Scenario: user tambah anggota tim dengan format email tidak valid
    Given user visit buatAi
    And user go to section "Kelola Anggota Tim"
    And user click tambah anggota tim
    And user fill name nama anggota "jasuke Automation"
    And user fill name alamat email "emailtidakvalid"
    And user fill kata sandi "Qwerty123"
    And user choose role "Customer Service"
    Then user click simpan
    Then user verify colom box "Email tidak valid"

  Scenario: user tambah anggota tim dengan kata sandi kosong
    Given user visit buatAi
    And user go to section "Kelola Anggota Tim"
    And user click tambah anggota tim
    And user fill name nama anggota "jasuke Automation"
    And user fill name alamat email "jasukeAT@gmail.com"
    And user fill kata sandi ""
    And user choose role "Customer Service"
    Then user verify button simpan disable

  Scenario: user tambah anggota tim dengan kata sandi kurang dari 8 karakter
    Given user visit buatAi
    And user go to section "Kelola Anggota Tim"
    And user click tambah anggota tim
    And user fill name nama anggota "jasuke Automation"
    And user fill name alamat email "jasukeAT@gmail.com"
    And user fill kata sandi "123"
    And user choose role "Customer Service"
    Then user click simpan
    Then user verify colom box "Kata Sandi Harus Terdiri Minimal 8 Karakter"

  Scenario: user tambah anggota tim dengan kata sandi tidak ada huruf besar
    Given user visit buatAi
    And user go to section "Kelola Anggota Tim"
    And user click tambah anggota tim
    And user fill name nama anggota "jasuke Automation"
    And user fill name alamat email "jasukeAT@gmail.com"
    And user fill kata sandi "123"
    And user choose role "Customer Service"
    Then user click simpan
    Then user verify colom box "Setidaknya 1 Huruf Besar"

  Scenario: user tambah anggota tim dengan email yang sudah terdaftar
    Given user visit buatAi
    And user go to section "Kelola Anggota Tim"
    And user click tambah anggota tim
    And user fill name nama anggota "jasuke Automation"
    And user fill name alamat email "asoy@gmail.com"
    And user fill kata sandi "Qwerty123"
    And user choose role "Customer Service"
    Then user click simpan

  Scenario: user tambah anggota tim Manager
    Given user visit buatAi
    When user login with credential
      |username           | password    |
      |AtBuatAi@gmail.com | qwerty123   |
    And user go to section "Kelola Anggota Tim"
    And user click tambah anggota tim
    And user fill name nama anggota "Tsunade Automation"
    And user fill name alamat email "TsunadeGacor@gmail.com"
    And user fill kata sandi "Qwerty123"
    And user choose role "Manager"
    Then user click simpan
    Then user verify "tambah anggota berhasil"


  Scenario: user want to delete CS account
    Given user visit buatAi
    And user go to section "Kelola Anggota Tim"
    And user search account "jasuke Automation"
    And user click delete account "jasuke Automation"
    Then user verify "Berhasil menghapus anggota tim ini"
    Then user verify "Email sudah digunakan"
  @masiFleaky
  Scenario: user wanto to delete Manager account
    Given user visit buatAi
    When user login with credential
      |username           | password    |
      |AtBuatAi@gmail.com | qwerty123   |
    And user go to section "Kelola Anggota Tim"
    And user search account "Tsunade Automation"
    And user click delete account "Tsunade Automation"
    Then user verify "Berhasil menghapus anggota tim ini"
