Feature: Coursera Automation Scenarios

  Scenario: Extract Web Development Courses
    Given the user is on the Coursera homepage
    When the user searches for "Web Development"
    And filters the results by "English" language and "Beginner" level
    Then the user extracts the name, rating, and duration of the first two courses

  Scenario: Extract Language Learning Data
    Given the user is on the Coursera homepage
    When the user searches for "languages"
    And scrolls 5 times to load language courses
    Then the user counts total loaded courses and extracts the top three

  Scenario: Validate Enterprise Form Error Message
    Given the user is on the Coursera homepage
    When the user navigates to the "For Enterprise" page
    And clicks on "Contact sales"
    And submits an invalid email "perry" in the form
    Then an error message for the invalid email should be displayed and captured