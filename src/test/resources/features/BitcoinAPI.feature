Feature: Bitcoin API Testing

  Scenario: Send GET request to Bitcoin API
    Given I have the Bitcoin API endpoint
    When I send a GET request
    Then the response status code should be 200
    And the response should contain "id" as "bitcoin"

  Scenario: Verify Bitcoin API response contains USD, GBP, and EUR prices
    Given I have the Bitcoin API endpoint
    When I send a GET request
    Then the response status code should be 200
    And the response should contain BPI currencies "usd", "gbp", "eur"

  Scenario: Verify Bitcoin API contains market cap and total volume for USD, GBP, and EUR
    Given I have the Bitcoin API endpoint
    When I send a GET request
    Then the response status code should be 200
    And the response should contain market cap and total volume for "usd", "gbp", "eur"

  Scenario: Verify Bitcoin API price change percentage over last 24 hours
    Given I have the Bitcoin API endpoint
    When I send a GET request
    Then the response status code should be 200
    And the response should contain price change percentage over the last 24 hours

  Scenario: Verify Bitcoin API homepage URL is not empty
    Given I have the Bitcoin API endpoint
    When I send a GET request
    Then the response status code should be 200
    And the homepage URL should not be empty