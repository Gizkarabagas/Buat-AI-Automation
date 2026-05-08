@test3 @essentialTest
Feature: change password

  Scenario: change password with valid credential
    Given user visit buatAi
    When user login with credential
      |username            | password    |
      |at2buatAi@gmail.com | Qwerty123   |
    And user go to section account setting
    And user click privasi & keamanan
    And user fill current password with "Qwerty123"
    And user fill new password with "Qwerty123"
    And user fill confirm new password with "Qwerty123"
    Then user click ganti password "berhasil Disimpan"

  Scenario: change password with invalid credential
    Given user visit buatAi
    And user go to section account setting
    And user click privasi & keamanan
    And user fill current password with "naruto"
    And user fill new password with "Qwerty123"
    And user fill confirm new password with "Qwerty123"
    Then user click ganti password "Gagal simpan, Kata sandi saat ini tidak sesuai"

  Scenario: change password with empty current password
    Given user visit buatAi
    And user go to section account setting
    And user click privasi & keamanan
    And user fill current password with ""
    And user fill new password with "Qwerty123"
    And user fill confirm new password with "Qwerty123"
    Then user click ganti password "Kata sandi sekarang harus diisi"

  Scenario: change password with empty new password
    Given user visit buatAi
    And user go to section account setting
    And user click privasi & keamanan
    And user fill current password with "Qwerty123"
    And user fill new password with ""
    And user fill confirm new password with "Qwerty123"
    Then user click ganti password "Setidaknya 1 huruf besar"