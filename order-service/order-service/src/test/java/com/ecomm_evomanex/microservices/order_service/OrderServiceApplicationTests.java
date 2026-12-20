package com.ecomm_evomanex.microservices.order_service;

import io.restassured.RestAssured;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.mysql.MySQLContainer;
import org.testcontainers.shaded.org.hamcrest.Matchers;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrderServiceApplicationTests {

	@ServiceConnection
	static MySQLContainer mySQLContainer = new MySQLContainer("mysql:8.4");
	@LocalServerPort
	private Integer port;

	@BeforeEach
	void setup() {
		RestAssured.baseURI = "http://localhost";
		RestAssured.port = port;
	}

	static {
		mySQLContainer.start();
	}

	@Test
	void shouldSubmitOrder() {
		String submitOrderJson = """
				   {
				   "skuCode": "iphone_13",
				   "price": 1200,
				   "quantity": 1
				}
				""";
		var responseBodyString = RestAssured.given()
				.contentType(io.restassured.http.ContentType.JSON)
				.body(submitOrderJson)
				.when()
				.post("/v1/api/order")
				.then()
				.statusCode(201)
				.extract()
				.body().asString();

		assertThat(responseBodyString).isEqualTo("Order Placed Successfully");
	}
}