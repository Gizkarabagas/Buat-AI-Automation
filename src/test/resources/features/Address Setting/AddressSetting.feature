@test4 @essentialTest
Feature: Address Setting


  Scenario: user add address setting with valid data
    Given user visit buatAi
    When user login with credential
      |username           | password    |
      |AtBuatAi@gmail.com | qwerty123   |
    And user go to address setting page
    And user click tambah alamat
    And user fill nama toko with "Toko maju jaya Automation"
    And user fill nama penanggung jawab with "robot"
    And user fill nomor telepon with "089513193288"
    And user choose kecamatan provinsi with "JAWA BARAT, BANDUNG, DAYEUHKOLOT, PASAWAHAN, 40256"
    Then user click Simpan
    Then user verify "Daftar Alamat Berhasil Ditambahkan"

  Scenario: user add address with empty nama toko
    Given user visit buatAi
    And user go to address setting page
    And user click tambah alamat
    And user fill nama penanggung jawab with "robot"
    And user fill nomor telepon with "089513193288"
    And user choose kecamatan provinsi with "JAWA BARAT, BANDUNG, DAYEUHKOLOT, PASAWAHAN, 40256"
    Then user click Simpan
    Then user verify warning message "nama toko harus diisi"


  Scenario: user add address with empty nama penanggung jawab
    Given user visit buatAi
    And user go to address setting page
    And user click tambah alamat
    And user fill nama toko with "Toko maju jaya Automation"
    And user fill nomor telepon with "089513193288"
    And user choose kecamatan provinsi with "JAWA BARAT, BANDUNG, DAYEUHKOLOT, PASAWAHAN, 40256"
    Then user click Simpan
    Then user verify warning message "nama Penanggung Jawab harus diisi"

  Scenario: user add address with empty nomot telepon
    Given user visit buatAi
    And user go to address setting page
    And user click tambah alamat
    And user fill nama toko with "Toko maju jaya Automation"
    And user fill nama penanggung jawab with "robot"
    And user choose kecamatan provinsi with "JAWA BARAT, BANDUNG, DAYEUHKOLOT, PASAWAHAN, 40256"
    Then user click Simpan
    Then user verify warning message "Nomor HP Penanggung Jawab harus diisi"

  Scenario: user add address with empty kecamatan provinsi
    Given user visit buatAi
    And user go to address setting page
    And user click tambah alamat
    And user fill nama toko with "Toko maju jaya Automation"
    And user fill nama penanggung jawab with "robot"
    And user fill nomor telepon with "089513193288"
    Then user click Simpan
    Then user verify warning message "Provinsi / Kota / Kecamatan / Kelurahan / Kode Pos harus diisi"

    Scenario: user delete address
      Given user visit buatAi
      And user go to address setting page
      And user search address with "Toko maju jaya Automation"
      And user click delete address
      Then user verify "hapus alamat berhasil"