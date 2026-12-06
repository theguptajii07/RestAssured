package Getting_Started;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.security.PublicKey;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Getting_Started {

    String base_Uri = "https://gt-app-enterprise-hccb-new.fieldassist.io/api/hccb/app-force-update";
    String bearer_token = "Bearer 193017_12300498_7KESF0LFkbOplfpy%2FbjMdnms%2Fm%2B8H68vjF11VzxqURg%3D";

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
                .baseUri(base_Uri)
                .when()
                .get("/config")
                .then().statusCode(200);

        given().
                header("Authorization", bearer_token)
                .baseUri(base_Uri)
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
                    .baseUri(base_Uri)
                    .when()
                    .get("/config")
                    .then()
                    .extract()
                    .response();

            System.out.println(res.asString());

            }

        public void extract_single_value() {
            String AppVersion = given()
                    .header("Authorization", bearer_token)
                    .baseUri(base_Uri)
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
