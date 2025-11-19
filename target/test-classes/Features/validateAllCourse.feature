Feature: All Course Page

  Scenario: validate all course page
    When navigate to all course page
    And verify the page title "All Courses"
    And go to Category Dropdown and choose to Software Development
    And Go to search course and search JavaScript
    Then All Course Page is validated successfully
