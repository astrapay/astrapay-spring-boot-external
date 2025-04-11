# 📒 Aplikasi Catatan Sederhana dengan Spring Boot dan H2 Database

## 📌 Deskripsi
Aplikasi ini adalah aplikasi catatan sederhana yang dikembangkan menggunakan Spring Boot versi 2 dan menggunakan database H2 (In-Memory). Aplikasi ini memungkinkan pengguna untuk membuat, melihat, dan menghapus catatan.

## 🛠️ Persyaratan
Sebelum menjalankan aplikasi, pastikan Anda telah menginstal:
- Java 11 atau lebih baru
- Maven 3.x

## 🚀 Cara Menjalankan Aplikasi
1. Clone repository ini ke komputer Anda.
2. Buka terminal atau command prompt dan arahkan ke folder proyek.
3. Jalankan perintah berikut untuk membangun dan menjalankan aplikasi:
   ```sh
   mvn spring-boot:run
   ```
4. Aplikasi akan berjalan pada `http://localhost:8000`.

## 🧪 Cara Menjalankan Unit Test
Untuk menjalankan unit test, gunakan perintah berikut:
```sh
mvn test
```
Hasil pengujian akan ditampilkan di terminal.

## ⚙️ Konfigurasi Database H2 (In-Memory)
Aplikasi ini menggunakan database H2 yang berjalan di memori. Konfigurasi defaultnya adalah sebagai berikut:
```properties
spring.datasource.url=jdbc:h2:mem:notesdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.show-sql=true
```

## Screenshot Request Response API :
1. Create note ![note - create](https://github.com/user-attachments/assets/e255f2ef-6fc9-4b35-b321-dad956a78336)

2. Get All Notes ![note - get all](https://github.com/user-attachments/assets/3032e63f-4d23-4843-9c28-2483ddd37529)

3. Delete note by id ![note - delete](https://github.com/user-attachments/assets/01624d6a-c951-46dc-9186-ed25803bdb3b)

4. Error bad request create note : ![image](https://github.com/user-attachments/assets/2b1b0bab-5d9a-4fe0-9e4f-dd9eed84caf3)

5. Emtpy content get all notes : ![image](https://github.com/user-attachments/assets/a69c387a-0bb0-4c7f-8e04-139049183f7c)

6. Error 404 id not found delete note: ![image](https://github.com/user-attachments/assets/61421919-858b-46de-9390-f30acaa83e21)

7. Error not support http method : ![image](https://github.com/user-attachments/assets/d4038dbe-c1b6-4fb0-978e-d7f3cce2104d)






