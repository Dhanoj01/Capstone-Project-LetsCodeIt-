Feature: Login

  Scenario: Successful Login with valid creentials
    Given user launch chrome browser
    When User opens the URL "https://www.letskodeit.com/home"
    And navigate to sign in page
    And Enter Email and Enter password
    And clicked the Login button
    Then The user is logged in successfully loged in.
