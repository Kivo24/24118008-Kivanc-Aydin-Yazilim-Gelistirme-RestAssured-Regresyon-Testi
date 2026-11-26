import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
// Rest Assured (given, when, then) ve Hamcrest (equalTo, lessThan vb.) doğrulama metotlarını içeri aktarıyoruz
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
/**
 * YAZILIM TEST MÜHENDİSLİĞİ PROJE ÖDEVİ
 * Konu: Rest Assured, Java, Maven ve JUnit kullanılarak Otomatik Servis Regresyon Testi
 */
public class ApiRegressionTest {
    /**
     * @BeforeAll: Tüm testler çalışmadan önce 1 kez çalışır.
     * Burada test edeceğimiz online örnek REST API servisinin ana adresini (Base URI) tanımlıyoruz.
     */
    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }
    // =========================================================================
    // 1. ÖRNEK: GET İSTEĞİ İLE OTOMATİK REGRESYON TESTİ
    // =========================================================================
    @Test
    @DisplayName("1. GET Testi - Kullanıcı Bilgilerini Çekme ve Doğrulama")
    public void getUserRegressionTest() {
        given()
            // Sunucudan JSON formatında cevap beklediğimizi belirtiyoruz
            .accept(ContentType.JSON)
        .when()
            // ---> İSTEK (REQUEST) ADIMI: Sunucudaki /users/1 adresine GET isteği gönderiyoruz
            .get("/users/1")
        .then()
            // Gelen tüm cevabı (Response) terminal ekranında canlı görmek için yazdırıyoruz
            .log().all()
            // ---> KONTROL 1: STATUS CODE KONTROLÜ
            // İsteğin başarılı olduğunu gösteren HTTP 200 (OK) durum kodunun döndüğünü doğruluyoruz
            .statusCode(200)
            // ---> KONTROL 2: RESPONSE BODY İÇERİSİNDE BEKLENEN DEĞER KONTROLLERİ
            // Gelen JSON cevabının içindeki id, name, username ve email alanlarının beklediğimiz değerlerle eşleştiğini kontrol ediyoruz
            .body("id", equalTo(1))
            .body("name", equalTo("Leanne Graham"))
            .body("username", equalTo("Bret"))
            .body("email", containsString("@"))
            // ---> KONTROL 3: X SÜRE ALTINDA CEVAP DÖNÜLDÜĞÜNÜN KONTROLÜ (Performans Kontrolü)
            // Servisin 3000 milisaniye (yani 3 saniye) altında cevap döndüğünü doğruluyoruz
            .time(lessThan(3000L));
    }
    // =========================================================================
    // 2. ÖRNEK: POST İSTEĞİ (REQUEST BODY İLE) OTOMATİK REGRESYON TESTİ
    // =========================================================================
    @Test
    @DisplayName("2. POST Testi - JSON Request Body Göndererek Yeni Kayıt Oluşturma")
    public void createPostRegressionTest() {
        // ---> REQUEST BODY HAZIRLIĞI:
        // POST isteği ile sunucuya göndereceğimiz JSON formatındaki istek gövdesi (Request Body)
        String requestBody = """
                {
                    "title": "Yazilim Test Muhendisligi Regresyon Testi",
                    "body": "Rest Assured ile otomatik GET ve POST regresyon testi.",
                    "userId": 1
                }
                """;
        given()
            // Gönderdiğimiz verinin JSON formatında olduğunu sunucuya bildiriyoruz
            .contentType(ContentType.JSON)
            // Hazırladığımız JSON Request Body'yi isteğin içine ekliyoruz
            .body(requestBody)
        .when()
            // ---> İSTEK (REQUEST) ADIMI: Sunucudaki /posts adresine POST isteği gönderiyoruz
            .post("/posts")
        .then()
            // Gelen cevabı terminal ekranında canlı görmek için yazdırıyoruz
            .log().all()
            // ---> KONTROL 1: STATUS CODE KONTROLÜ
            // Sunucuda yeni bir kayıt başarıyla oluşturulduğu için HTTP 201 (Created) durum kodunu doğruluyoruz
            .statusCode(201)
            // ---> KONTROL 2: RESPONSE BODY İÇERİSİNDE BEKLENEN DEĞER KONTROLLERİ
            // Gönderdiğimiz title, body ve userId değerlerinin cevapta doğru döndüğünü ve yeni bir id atandığını kontrol ediyoruz
            .body("title", equalTo("Yazilim Test Muhendisligi Regresyon Testi"))
            .body("body", containsString("Rest Assured"))
            .body("userId", equalTo(1))
            .body("id", notNullValue())
            // ---> KONTROL 3: X SÜRE ALTINDA CEVAP DÖNÜLDÜĞÜNÜN KONTROLÜ (Performans Kontrolü)
            // POST işleminin de 3000 milisaniye (3 saniye) altında tamamlandığını doğruluyoruz
            .time(lessThan(3000L));
    }
}