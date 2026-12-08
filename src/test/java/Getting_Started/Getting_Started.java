package Getting_Started;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import io.github.cdimascio.dotenv.Dotenv;

import java.security.PublicKey;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Getting_Started {

    private static Dotenv dotenv;
    private static String bearer_token;

    @BeforeClass
    public static void setup(){
        dotenv = Dotenv.load();
        RestAssured.baseURI = dotenv.get("base_Uri");
        bearer_token = dotenv.get("bearer_token");
    }

    @Test
    public void simple_get_request() {

        int AppVersion = 4047;
        String AppVariant = "AUTO";
        int Soft_Update = 4047;
        String Soft_Update_Msg = "We've just released a new update! This version includes several improvements to enhance performance and stability. Update now to get the best experience.";
        Integer Hard_Update = null;
        String Hard_Update_Msg = null;
        Integer StageValue = null;
        String StageMessage = null;
        String ForceUpdateLink = "https://apps.apple.com/in/app/fieldassist-gt/id1586120346";
        Integer CohortId = null;
        boolean IsCohortConfig = false;

        given().
                header("Authorization", bearer_token)
                .when()
                .get("/config")
                .then().statusCode(200);

        given().
                header("Authorization", bearer_token)
                .when()
                .get("/config")
                .then().statusCode(200)
                .body(
                        "AppVersion", equalTo(AppVersion),
                        "AppVariant", equalTo(AppVariant),
                        "Soft_Update", equalTo(Soft_Update),
                        "Soft_Update_Msg", equalTo(Soft_Update_Msg),
                        "Hard_Update", equalTo(Hard_Update),
                        "Hard_Update_Msg", equalTo(Hard_Update_Msg),
                        "StageValue", equalTo(StageValue),
                        "StageMessage", equalTo(StageMessage),
                        "ForceUpdateLink", equalTo(ForceUpdateLink),
                        "CohortId", equalTo(CohortId),
                        "IsCohortConfig", equalTo(IsCohortConfig)
                );

    }

        @Test
        public void extract_response_data() {
            Response res = given()
                    .header("Authorization", bearer_token)
                    .when()
                    .get("/config")
                    .then()
                    .extract()
                    .response();

            System.out.println(res.asString());

            }

        @Test
        public void extract_single_value() {
            int AppVersion = given()
                    .header("Authorization", bearer_token)
                    .when()
                    .get("/config")
                    .then()
                    .statusCode(200)
                    .body("AppVersion", equalTo(4047))
                    .extract().path("AppVersion");

            System.out.println(AppVersion);
            System.out.println("testAPI");

    }
}
