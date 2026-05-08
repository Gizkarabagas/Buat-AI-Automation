@Test1 @essentialTest
Feature: login BuatAi

  Scenario: user login with wrong password
    Given user visit buatAi
      When user login with credential
        |username           | password|
        |AtBuatAi@gmail.com | aselole |
      Then user verify "Pastikan anda memasukan email dan sandi yang benar"

  Scenario: user login with wrong email
    Given user visit buatAi
    When user login with credential
      |username              | password    |
      |Ati@gmail.com         | qwerty123   |
    Then user verify "Pastikan anda memasukan email dan sandi yang benar"

  Scenario: user not fill email
    Given user visit buatAi
    When user login with credential and delete email
      |username           | password    |
      |AtBuatAi@gmail.com | qwerty123   |
    Then user verify "Email harus diisi"

  Scenario: user not fill password
    Given user visit buatAi
    When user login with credential and delete Password
      |username           | password    |
      |AtBuatAi@gmail.com | qwerty123   |
    Then user verify "kata sandi harus diisi"

  Scenario: user not fill email and password
    Given user visit buatAi
    When user login with credential and delete Password and email
      |username           | password    |
      |AtBuatAi@gmail.com | qwerty123   |
    Then user verify "Email harus diisi"
    Then user verify "kata sandi harus diisi"

  Scenario: user not have account and redicect to mengantar
    Given user visit buatAi
    When user click daftar
    Then user redirect to "https://app.mengantar.com/register?redirect=buatai"

  Scenario: user click lupa kata sandi
    Given user visit buatAi
    When user click lupa kata sandi
    Then user redirect to "https://app.mengantar.com/forgot-password"

  Scenario: user go to buat Ai
    Given user visit buatAi
    Then user will redirect to homepage and see text "Selamat Datang Kembali di Buat.AI"

  Scenario: success login BuatAi
    Given user visit buatAi
    When user login with credential
      |username           | password    |
      |AtBuatAi@gmail.com | qwerty123   |
    Then user will redirect to homepage and see text "Kelola AI"