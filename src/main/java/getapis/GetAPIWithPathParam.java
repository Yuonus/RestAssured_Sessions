package getapis;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class GetAPIWithPathParam {
	
	// Part 2: REST Assured (The Hard-Coded Test)
	@Test
	public void getCircuitDataAPIWith_YearTest() {
		baseURI = "https://api.jolpi.ca/ergast";
		
		given().log().all()
			.pathParam("year", "2022")
				.when().log().all()
					.get("/f1/{year}/circuits.json")
						.then()
							.assertThat()
								.statusCode(200)
									.and()
										.body("MRData.CircuitTable.season", equalTo("2022"))
											.and()
												.body("MRData.CircuitTable.Circuits.circuitId", hasSize(22));
	}
	
	// Part 3: REST Assured & DataProvider (The Automation)
	
	/*		Scenario
	 	Year		Circuits
	 	2023		22
	 	2017		20
	 	2024		24
	 	1994		16
	 	2026		24
	 	
	 	1: I don't want to keep changing the year values like 2022, 2023, 2015, 1994 ... etc. But I need to test different years
	 	2: To test different years you can use the Data-Provider concept -- Data Driven Approach
	 	3: Data-Provider returns 2-Dimensional Object array
	 */
	
	@DataProvider
	public Object[][] getCircuitYearData() {
		return new Object[][] {
			{"2023", 22},
			{"2017", 20},
			{"2024", 24},
			{"1994", 16},
			{"2026", 24}
		};
	}
	
	@Test(dataProvider = "getCircuitYearData")
	public void getCircuitDataAPIWith_Year_DataProvider_Test(String selectingYear, int totalCircuits) {
		baseURI = "https://api.jolpi.ca/ergast";
		
		given().log().all()
			.pathParam("year", selectingYear)
				.when().log().all()
					.get("/f1/{year}/circuits.json")
						.then()
							.assertThat()
								.statusCode(200)
									.and()
										.body("MRData.CircuitTable.season", equalTo(selectingYear))
											.and()
												.body("MRData.CircuitTable.Circuits.circuitId", hasSize(totalCircuits));
		// Holding parameters are per the number of the columns
	}

}
