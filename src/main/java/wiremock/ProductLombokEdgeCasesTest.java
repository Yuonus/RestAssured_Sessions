package wiremock;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import static com.github.tomakehurst.wiremock.client.WireMock.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import tools.jackson.databind.ObjectMapper;


public class ProductLombokEdgeCasesTest {

	private WireMockServer wireMockServer;
	private final ObjectMapper mapper = new ObjectMapper();

	@BeforeClass
	public void startServer() {
		wireMockServer = new WireMockServer(WireMockConfiguration.options().dynamicPort());
		wireMockServer.start();
		RestAssured.baseURI = "http://localhost";
		RestAssured.port = wireMockServer.port();
	}

	@AfterClass
	public void stopServer() {
		if (wireMockServer != null) {
			wireMockServer.stop();
		}
	} 

	@Test
    public void shouldIgnoreUnknownFieldsAndHandleNullRating() throws Exception {
        String jsonWithExtrasAndNullRating = """
                [
                  {
                    "id": 10,
                    "title": "SanDisk SSD PLUS 1TB",
                    "price": 109.0,
                    "description": "Easy upgrade for faster boot up",
                    "category": "electronics",
                    "image": "https://example.com/ssd.png",
                    "rating": null,
                    "internalWarehouseCode": "WH-99",
                    "discountPercent": 15
                  },
                  {
                    "id": 11,
                    "title": "USB-C Hub",
                    "price": 29.99,
                    "description": "7-in-1 aluminum hub",
                    "category": "electronics",
                    "image": "https://example.com/hub.png",
                    "rating": {
                      "rate": 4.7,
                      "count": 340,
                      "verifiedPurchases": 290
                    }
                  }
                ]
                """;

        wireMockServer.stubFor(get(urlEqualTo("/products"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody(jsonWithExtrasAndNullRating)));

        Response response = given()
            .when()
                .get("/products");

        response.then().statusCode(200);

        ProductLombok[] products = mapper.readValue(response.getBody().asString(), ProductLombok[].class);

        assertEquals(products.length, 2);

        // First product has null rating and extra top-level fields
        ProductLombok first = products[0];
        assertEquals(first.getId(), 10);
        assertNull(first.getRating(), "Expected rating to be null when JSON rating is null");

        // Second product has populated rating plus an extra nested field
        ProductLombok second = products[1];
        assertNotNull(second.getRating());
        assertEquals(second.getRating().getRate(), 4.7);
        assertEquals(second.getRating().getCount(), 340);
	}
}
