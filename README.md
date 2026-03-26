# Notification Service (Bildirim Servisi)

Bu proje, Spring Boot kullanılarak geliştirilmiş kapsamlı bir bildirim (Push Notification ve E-posta) yönetim servisidir. Kullanıcı yönetimi, cihaz kaydı, Firebase üzerinden anlık bildirim (Push Notification) gönderimi ve SMTP üzerinden e-posta (Metin ve HTML) gönderimi gibi özellikleri içermektedir.

## 🚀 Teknolojiler ve Araçlar

- **Java 25**
- **Spring Boot 3.x**
- **PostgreSQL**
- **Firebase Admin SDK** (Push Bildirimleri için)
- **Spring Boot Mail** (E-posta gönderimi için)
- **MapStruct & Lombok** (Veri dönüşümleri ve boilerplate kod azaltımı)
- **Springdoc OpenAPI (Swagger)** (API Dokümantasyonu)
- **Gradle** (Proje yönetimi)

## 🎯 Özellikler

1. **Kullanıcı Yönetimi (`/api/users`)**
   - Kullanıcı oluşturma, güncelleme, silme ve listeleme.
2. **Push Bildirim Cihaz Yönetimi (`/api/v1/push/devices`)**
   - Kullanıcıların cihazlarını kaydetme (FCM Token ile).
   - Cihazları listeleme, silme ve devre dışı bırakma.
3. **Push Bildirim Gönderimi (`/api/v1/push`)**
   - Belirli bir kullanıcıya ait cihazlara Push bildirim gönderme.
   - Bildirim geçmişini sorgulama.
4. **E-posta Gönderimi (`/api/v1/mails`)**
   - Düz metin (Text) veya HTML formatında e-posta gönderme.

## ⚙️ Kurulum ve Çalıştırma

### Ön Koşullar

- **Java 25** yüklü olmalıdır.
- **PostgreSQL** veritabanı çalışıyor olmalıdır.
- Firebase Console'dan alınmış bir **Service Account JSON** dosyası olmalıdır.
- E-posta gönderimi için bir SMTP hesabı (örn. Gmail App Password) gereklidir.

### Çevresel Değişkenler (Environment Variables)

Projeyi çalıştırmadan önce aşağıdaki çevresel değişkenleri ortamınıza eklemeniz gerekmektedir:

| Değişken Adı | Açıklama |
|---|---|
| `DB_USERNAME` | PostgreSQL veritabanı kullanıcı adı |
| `DB_PASSWORD` | PostgreSQL veritabanı şifresi |
| `MAIL_USERNAME` | SMTP e-posta adresi (örn. kullanici@gmail.com) |
| `MAIL_PASSWORD` | SMTP şifresi veya Uygulama Şifresi (App Password) |
| `FIREBASE_JSON` | Firebase service account JSON dosyasının veri yolu veya içeriği |

*(Not: `application.yaml` dosyasında `firebase.servive-account` şeklinde yazım yanlışı (typo) bulunmaktadır, konfigürasyonu buna göre yapınız veya kod üzerindeki typo'yu `service-account` olarak düzeltiniz.)*

### Veritabanı Ayarları
Varsayılan olarak uygulama `jdbc:postgresql://localhost:5444/notification` adresine bağlanmaya çalışır. Gerekirse `application.yaml` dosyasından bu portu (genelde 5432'dir) ve adresi kendi veritabanınıza göre güncelleyebilirsiniz.

### Projeyi Derleme ve Çalıştırma

Projeyi derlemek ve çalıştırmak için proje kök dizininde aşağıdaki komutu çalıştırabilirsiniz:

```bash
# Windows için:
gradlew.bat bootRun

# Linux/Mac için:
./gradlew bootRun
```

Uygulama varsayılan olarak **8383** portunda çalışacaktır.

## 📚 API Dokümantasyonu (Swagger UI)

Uygulama çalıştıktan sonra tüm API endpoint'lerini detaylı olarak incelemek ve test etmek için tarayıcınızdan aşağıdaki adrese gidebilirsiniz:

- [http://localhost:8383/swagger-ui/index.html](http://localhost:8383/swagger-ui/index.html)

## 📁 Proje Yapısı

Temel paket yapısı aşağıdaki gibidir:
- `com.mft.notification.common`: Ortak özellikler (Kullanıcı yönetimi, hata yakalama/GlobalExceptionHandler vs.)
- `com.mft.notification.mail`: E-posta gönderim işlemleri (Controller, Service, DTOs).
- `com.mft.notification.push`: Firebase entegrasyonu, Cihaz kaydı ve Push bildirim işlemleri.
