# Rest Assured ile Otomatik Servis Regresyon Testi Projesi

Bu proje, **Yazılım Test Mühendisliği Proje Ödevi** kapsamında **Java**, **Maven**, **JUnit 5** ve **Rest Assured** kütüphaneleri kullanılarak geliştirilmiş otomatik bir REST API servis regresyon testi uygulamasıdır.

---

## 📌 1. Projenin Amacı ve Kapsamı
Yazılım geliştirme yaşam döngüsünde (SDLC) servislerde yapılan değişikliklerin mevcut çalışan fonksiyonaliteyi ve performansı bozmadığını (**Regresyon Testi**) otomatik olarak doğrulamaktır.

* **Test Edilen Online Servis:** `https://jsonplaceholder.typicode.com`
* **Kullanılan Teknolojiler:**
  * **Dil:** Java (JDK 17+)
  * **Bağımlılık ve Proje Yönetimi:** Apache Maven (`pom.xml`)
  * **Test Koşum Çerçevesi:** JUnit 5 (`junit-jupiter 5.10.2`)
  * **API Test Kütüphanesi:** Rest Assured (`rest-assured 5.4.0`)

---

## 🧪 2. Uygulanan Otomatik Test Senaryoları (`ApiRegressionTest.java`)

### Senaryo 1: `GET` İsteği ile Otomatik Regresyon Testi (`getUserRegressionTest`)
* **İstek (Request):** `GET https://jsonplaceholder.typicode.com/users/1`
* **Gerçekleştirilen Kontroller (Assertions):**
  1. **Status Code Kontrolü:** HTTP durum kodunun `200 OK` olduğunun doğrulanması (`.statusCode(200)`).
  2. **Response Body Kontrolü:** Dönen JSON cevabı içerisindeki alanların beklenen değerlerle eşleştiğinin doğrulanması:
     * `id` $\rightarrow$ `1`
     * `name` $\rightarrow$ `"Leanne Graham"`
     * `username` $\rightarrow$ `"Bret"`
     * `email` $\rightarrow$ `"@"` karakteri içerdiğinin kontrolü
  3. **Yanıt Süresi (Performans) Kontrolü:** Cevabın `3000 ms` (3 saniye) altında döndüğünün doğrulanması (`.time(lessThan(3000L))`).

### Senaryo 2: `POST` İsteği (JSON Request Body İle) Otomatik Regresyon Testi (`createPostRegressionTest`)
* **İstek (Request):** `POST https://jsonplaceholder.typicode.com/posts`
* **Gönderilen JSON Request Body:**
  ```json
  {
      "title": "Yazilim Test Muhendisligi Regresyon Testi",
      "body": "Rest Assured ile otomatik GET ve POST regresyon testi.",
      "userId": 1
  }
  ```
* **Gerçekleştirilen Kontroller (Assertions):**
  1. **Status Code Kontrolü:** Yeni kayıt başarıyla oluşturulduğu için HTTP durum kodunun `201 Created` olduğunun doğrulanması (`.statusCode(201)`).
  2. **Response Body Kontrolü:** Gönderilen `title`, `body`, `userId` değerlerinin cevap içerisinde doğru döndüğünün ve sunucu tarafından yeni bir `id` (`notNullValue()`) atandığının doğrulanması.
  3. **Yanıt Süresi (Performans) Kontrolü:** Cevabın `3000 ms` (3 saniye) altında döndüğünün doğrulanması (`.time(lessThan(3000L))`).

---

## 📊 3. Test Koşum Sonuçları (Test Özet Raporu)

| Test Senaryosu | HTTP Metodu | Endpoint | Status Code Kontrolü | Response Body Kontrolü | Süre Kontrolü (< 3000 ms) | Sonuç |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| `getUserRegressionTest` | `GET` | `/users/1` | `200 OK` (Başarılı) | `id=1, name=Leanne Graham` (Başarılı) | `< 3000 ms` (Başarılı) | ✅ **PASSED** |
| `createPostRegressionTest` | `POST` | `/posts` | `201 Created` (Başarılı) | `title, body, userId, id=101` (Başarılı) | `< 3000 ms` (Başarılı) | ✅ **PASSED** |

* **Toplam Koşturulan Test:** 2
* **Başarılı (Passed):** 2
* **Başarısız (Failed):** 0
* **Genel Durum:** `BUILD SUCCESS`

---

## 🚀 4. Projeyi Çalıştırma
VS Code veya IntelliJ IDEA üzerinden `ApiRegressionTest.java` sınıfının solundaki **▶️ (Run Test)** butonuna tıklayarak veya terminalden aşağıdaki Maven komutu ile çalıştırabilirsiniz:

```bash
mvn test
```

## 📂 5. Proje Dosya Yapısı
* `pom.xml` — Maven bağımlılıkları (Rest Assured & JUnit 5)
* `src/test/java/ApiRegressionTest.java` — GET ve POST otomatik regresyon testi kodları
* `Yapay_Zeka_Destekli_Yazilim_Test_Muhendisligi_Sunum.pptx` — Proje sunum dosyası (PowerPoint)
* `Yapay_Zeka_Destekli_Yazilim_Test_Muhendisligi_Sunum.html` — Tarayıcıda tam ekran çalışan interaktif sunum dosyası
