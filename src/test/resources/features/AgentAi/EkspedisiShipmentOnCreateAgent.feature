 @essentialTest
Feature: select ekspedisi on create agent

  Scenario: select ekspedisi JNE, J&T, Sicepat, Lion Parcel, Anteraja
    Given user visit buatAi
    When user login with credential
      |username           | password    |
      |AtBuatAi@gmail.com | qwerty123   |
    And user go to section agent
    And user search agent "Jadi draft"
    And user click ubah agent
    And user click ekespedisi :
    |jne        |
    |si-cepat   |
    |lion-parcel|
    |anteraja   |
  And user click selanjutnya
  Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"
  And user search agent "Jadi draft"
  And user click ubah agent
  Then user verify ekspedisi checked :
    |jne        |
    |si-cepat   |
    |lion-parcel|
    |anteraja   |
    
  Scenario: select ekspedisi All Ekspedisi
    Given user visit buatAi
    And user go to section agent
    And user search agent "Jadi draft"
    And user click ubah agent
    And user click all ekspedisi
    And user click selanjutnya
    Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"
    And user search agent "Jadi draft"
    And user click ubah agent
    Then user verify ekspedisi checked :
      |jne        |
      |si-cepat   |
      |lion-parcel|
      |anteraja   |
      |sap-express|
      |ninja      |
      |id-express |
      |j-t        |

  Scenario: select favorite expedisi Sicepat, Lion Parcel
    Given user visit buatAi
    And user go to section agent
    And user search agent "Jadi draft"
    And user click ubah agent
    And user click favorite ekspedisi :
    | si-cepat   |
    | lion-parcel|
    And user click selanjutnya
    Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"
    And user search agent "Jadi draft"
    And user click ubah agent
    Then user verify favorite ekspedisi checked :
    | si-cepat   |
    | lion-parcel|

  Scenario: select unfavorite expedisi Sicepat, Lion Parcel
    Given user visit buatAi
    And user go to section agent
    And user search agent "Jadi draft"
    And user click ubah agent
    And user click Unfavorite ekspedisi :
      | si-cepat   |
      | lion-parcel|
    And user click selanjutnya
    Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"
    And user search agent "Jadi draft"
    And user click ubah agent
    Then user verify unfavorite ekspedisi unchecked :
      | si-cepat   |
      | lion-parcel|