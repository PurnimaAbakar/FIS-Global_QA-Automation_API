package steps;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.*;

public class BitcoinAPISteps {
    String endpoint;
    Response response;

    @Given("I have the Bitcoin API endpoint")
    public void i_have_the_bitcoin_api_endpoint() {
        endpoint = "https://api.coingecko.com/api/v3/coins/bitcoin";
    }

    @When("I send a GET request")
    public void i_send_a_get_request() {
        response = given()
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer statusCode) {
        assertEquals((Integer) response.getStatusCode(), statusCode, "Status code mismatch!");
    }

    @Then("the response should contain {string} as {string}")
    public void the_response_should_contain_as(String key, String expectedValue) {
        String actualValue = response.jsonPath().getString(key);
        assertEquals(actualValue, expectedValue, "Value mismatch for key: " + key);
    }

    //2nd test
    @Then("the response should contain BPI currencies {string}, {string}, {string}")
    public void the_response_should_contain_bpi_currencies(String currency1, String currency2, String currency3) {
        Map<String, Object> currentPrices = response.jsonPath().getMap("market_data.current_price");
        assertNotNull(currentPrices, "current_price object is missing!");

        assertTrue(currentPrices.containsKey(currency1.toLowerCase()), currency1 + " not found in current_price");
        assertTrue(currentPrices.containsKey(currency2.toLowerCase()), currency2 + " not found in current_price");
        assertTrue(currentPrices.containsKey(currency3.toLowerCase()), currency3 + " not found in current_price");
    }

    //3rd test
    @Then("the response should contain market cap and total volume for {string}, {string}, {string}")
    public void the_response_should_contain_market_cap_and_total_volume(String currency1, String currency2, String currency3) {
        // Extract market cap & total volume objects from JSON
        Map<String, Object> marketCaps = response.jsonPath().getMap("market_data.market_cap");
        Map<String, Object> totalVolumes = response.jsonPath().getMap("market_data.total_volume");

        assertNotNull(marketCaps, "market_cap object is missing!");
        assertNotNull(totalVolumes, "total_volume object is missing!");

        // Check each currency for non-null values
        assertTrue(marketCaps.containsKey(currency1), "Market cap for " + currency1 + " is missing!");
        assertTrue(marketCaps.containsKey(currency2), "Market cap for " + currency2 + " is missing!");
        assertTrue(marketCaps.containsKey(currency3), "Market cap for " + currency3 + " is missing!");

        assertTrue(totalVolumes.containsKey(currency1), "Total volume for " + currency1 + " is missing!");
        assertTrue(totalVolumes.containsKey(currency2), "Total volume for " + currency2 + " is missing!");
        assertTrue(totalVolumes.containsKey(currency3), "Total volume for " + currency3 + " is missing!");

        // Ensure values are > 0
        assertTrue(Double.parseDouble(marketCaps.get(currency1).toString()) > 0, "Market cap for " + currency1 + " is zero!");
        assertTrue(Double.parseDouble(marketCaps.get(currency2).toString()) > 0, "Market cap for " + currency2 + " is zero!");
        assertTrue(Double.parseDouble(marketCaps.get(currency3).toString()) > 0, "Market cap for " + currency3 + " is zero!");

        assertTrue(Double.parseDouble(totalVolumes.get(currency1).toString()) > 0, "Total volume for " + currency1 + " is zero!");
        assertTrue(Double.parseDouble(totalVolumes.get(currency2).toString()) > 0, "Total volume for " + currency2 + " is zero!");
        assertTrue(Double.parseDouble(totalVolumes.get(currency3).toString()) > 0, "Total volume for " + currency3 + " is zero!");
    }

    //4th test
    @Then("the response should contain price change percentage over the last 24 hours")
    public void the_response_should_contain_price_change_percentage_over_the_last_24_hours() {
        Double priceChange24h = response.jsonPath().getDouble("market_data.price_change_percentage_24h");

        assertNotNull(priceChange24h, "price_change_percentage_24h is missing!");
        assertTrue(priceChange24h != 0, "Price change percentage is zero, which is unlikely for 24h change.");
        System.out.println("Price Change in last 24h: " + priceChange24h + "%");
    }

    //5th test
    @Then("the homepage URL should not be empty")
    public void the_homepage_url_should_not_be_empty() {
        String homepageUrl = response.jsonPath().getString("links.homepage[0]");
        assertNotNull(homepageUrl, "Homepage URL is null!");
        assertFalse(homepageUrl.trim().isEmpty(), "Homepage URL is empty!");
        System.out.println("Homepage URL: " + homepageUrl);
    }
}

