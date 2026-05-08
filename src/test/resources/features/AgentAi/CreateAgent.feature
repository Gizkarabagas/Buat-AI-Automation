@test2 @essentialTest
  Feature: Create Agent

  Scenario: Create Agent
   Given user visit buatAi
   When user login with credential
        |username           | password    |
        |AtBuatAi@gmail.com | qwerty123   |
   And user go to section agent
   And user click create Agent
   And user fill name agent with "Automation Test"
   And user click selanjutnya
   And user search knowledge "sepatu warna warni"
   Then user click simpan dan terbitkan "Berhasil simpan dan latih AI"

  Scenario: user click contoh balasan AI
   Given user visit buatAi
   And user go to section agent
   And user search agent "Automation Test"
   And user click ubah agent
   And user click contoh balasan AI
   Then user verify "Contoh Balasan Agen AI"

  Scenario: Create edit name agent
   Given user visit buatAi
   And user go to section agent
   And user search agent "Automation Test"
   And user click ubah agent
   And user fill name agent with "Automation edit 1"
   And user click selanjutnya
   Then user click simpan dan terbitkan "Berhasil simpan dan latih AI"

  Scenario: user search empty knowledge on agent setting
    Given user visit buatAi
    And user go to section agent
    And user search agent "missing gan"
    And user click ubah agent
    And user click selanjutnya
    And user search empty knowledge "asdfghjkl"
    Then user verify "Produk yang kamu cari tidak tersedia"

  Scenario: user search empty agent
    Given user visit buatAi
    And user go to section agent
    And user search agent "asasasasasa"
    Then user verify "Data Tidak Ditemukan"

   Scenario: user save as agent draft
     Given user visit buatAi
     And user go to section agent
     And user search agent "Jadi draft"
     And user click ubah agent
     And user fill name agent with "Jadi draft dulu1"
     And user fill welcome message with "hai bro dsini agentnya jadi draft dulu"
     And user click selanjutnya
     Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"

  Scenario: user create agent with waktu tunggu 10 detik
    Given user visit buatAi
    And user go to section agent
    And user search agent "Jadi draft"
    And user click ubah agent
    And user fill waktu tunggu "10 detik" detik
    And user click selanjutnya
    Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"

    Scenario: user create agent with waktu tunggu 1 detik
      Given user visit buatAi
      And user go to section agent
      And user search agent "Jadi draft"
      And user click ubah agent
      And user fill waktu tunggu "1 detik" detik
      And user click selanjutnya
      Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"

    Scenario: user create agent with waktu tunggu 3 detik
      Given user visit buatAi
      And user go to section agent
      And user search agent "Jadi draft"
      And user click ubah agent
      And user fill waktu tunggu "3 detik" detik
      And user click selanjutnya
      Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"

    Scenario: user create agent with waktu tunggu 5 detik
      Given user visit buatAi
      And user go to section agent
      And user search agent "Jadi draft"
      And user click ubah agent
      And user fill waktu tunggu "5 detik" detik
      And user click selanjutnya
      Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"

    Scenario: user create agent with waktu tunggu Atur sendiri
      Given user visit buatAi
      And user go to section agent
      And user search agent "Jadi draft"
      And user click ubah agent
      And user fill waktu tunggu "Atur sendiri" detik
      And user fill waktu tunggu atur sendiri "8" detik
      And user click selanjutnya
      Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"

    Scenario: change draft to publish agent
      Given user visit buatAi
      And user go to section agent
      And user search agent "Jadi draft dulu1"
      And user click ubah agent
      And user fill name agent with "Jadi draft"
      And user click selanjutnya
      Then user click simpan dan terbitkan "Berhasil simpan dan latih AI"

   Scenario: user want see data product on agent setting
     Given user visit buatAi
     And user go to section agent
     And user search agent "Jadi draft"
     And user click ubah agent
     And user click selanjutnya
     And user click see data product
     Then user verify "Perintah AI"

  Scenario: user add welcome message
    Given user visit buatAi
    And user go to section agent
    And user search agent "missing gan"
    And user click ubah agent
    And user fill welcome message with "hai bro selamat datang di agent qm"
    And user click selanjutnya
    Then user click simpan sebagai draft "Berhasil disimpan sebagai draft"

  Scenario: user delete agent ai
    Given user visit buatAi
    And user go to section agent
    And user search agent "Automation edit 1"
    And user delete agent ai
    Then user see pop up "hapus agen AI berhasil"