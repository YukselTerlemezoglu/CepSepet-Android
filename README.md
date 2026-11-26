CepSepet 📱
CepSepet, Android Studio'da Java ve XML kullanılarak geliştirilmiş, ürün listeleme ve yönetimi odaklı bir Android uygulamasıdır. Mobil Uygulama Geliştirme dersi kapsamında hazırlanmıştır.

Uygulama, kullanıcı kaydı ve giriş işlemlerinin yanı sıra ürün ekleme, listeleme, güncelleme, silme, arama ve kategoriye göre filtreleme özelliklerini içerir. Veriler cihaz üzerinde yerel olarak saklanır.

Özellikler
- Kullanıcı kaydı ve giriş: Kullanıcı bilgilerini kaydetme ve giriş doğrulama
- Yerel veri saklama: Kullanıcı bilgileri için SharedPreferences, ürün kayıtları için SQLite
- Ürün yönetimi: Ürün adı, stok adedi, fiyat ve kategori bilgileriyle ürün ekleme, güncelleme ve silme
- Ürün listesi: RecyclerView ile ürünleri kartlar halinde görüntüleme
- Arama ve filtreleme: Ürün adına göre arama ve kategori seçimi; iki filtreyi birlikte kullanabilme
- Navigasyon menüsü: Ana Sayfa, Hesabım, İletişim, KVKK ve Çıkış Yap bölümleri
- Arayüz: XML tabanlı ekranlar, ürün kartları ve şifre göster/gizle seçeneği
İlk kurulumda veritabanına 10 örnek ürün eklenir.

Kullanılan Teknolojiler
Teknoloji	Kullanım amacı
Java	Uygulama mantığı
XML	Arayüz tasarımı
SQLite / SQLiteOpenHelper	Ürün veritabanı ve CRUD işlemleri
SharedPreferences	Kullanıcı bilgilerinin yerel olarak saklanması
RecyclerView / Adapter	Ürün listesinin gösterilmesi
Fragment / DrawerLayout	Sayfa içerikleri ve yan menü
Android Studio / Gradle	Geliştirme ve derleme


Nasıl Çalışır?
1. Kullanıcı kayıt ekranından hesap oluşturur ve giriş yapar.
2. Ana Sayfa'da ürünler listelenir. Ürünler aratılabilir ve kategoriye göre filtrelenebilir.
3. Ürün Yönetimi ekranında yeni ürün eklenebilir, mevcut ürünler düzenlenebilir veya silinebilir.
4. Ana Sayfa'ya dönüldüğünde güncel ürünler yeniden yüklenir.
5. 
Kurulum
1. Bu repository'yi klonlayın:
   git clone https://github.com/YukselTerlemezoglu/CepSepet-Android.git
2. Projeyi Android Studio ile açın.
3. Gradle senkronizasyonunun tamamlanmasını bekleyin. Gerekli Android SDK bileşenleri istenirse kurun.
4. Bir Android emülatörü veya USB hata ayıklaması açık bir Android cihaz seçip Run ile uygulamayı başlatın.

Veri Saklama ve Kapsam
- Ürünler cihazdaki yerel SQLite veritabanında saklanır; uzak bir sunucu kullanılmaz.
- Kullanıcı bilgileri SharedPreferences üzerinde tutulur. Parola, düz metin yerine salt ile PBKDF2 tabanlı bir özet kullanılarak doğrulanır.
- Proje eğitim amaçlıdır; gerçek alışveriş, sepet, ödeme veya çevrimiçi kullanıcı hesabı sistemi içermez.

Proje Durumu
Ders projesi kapsamında geliştirilmiş ve temel özellikleri test edilmiştir. İleride yeni özellikler ve tasarım iyileştirmeleri eklenebilir.
