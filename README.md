# Simple Notes Application

Aplikasi sederhana untuk menambah, menghapus, dan menampilkan daftar catatan (notes).  
Dibuat dengan **Java Spring Boot** (backend) dan **Angular** (frontend).  
Data disimpan **in-memory** (tanpa database eksternal).

---

## 🚀 Tech Stack
- **Backend**: Java 17, Spring Boot 2.7.x
- **Frontend**: Angular 2+ (standalone components)
- **Build Tool**: Maven
- **Storage**: In-memory (ConcurrentHashMap)

---

## ⚙️ Cara Menjalankan

### 1. Backend (Spring Boot)
Pastikan **JDK 17** sudah terinstall.



```bash
cd astrapay-spring-boot-external
mvn spring-boot:run
```
### 2. Frontend (Angular)
Pastikan Node.js & Angular CLI sudah terinstall.
```bash
cd notes-app
npm install
ng serve -o
```

---

## 🧪 Testing API (Postman)
### GET all notes

```bash
GET http://localhost:8000/api/notes
```

#### Respon:
```json
[]
```

### POST note baru
```text
POST http://localhost:8000/api/notes
Content-Type: application/json

{ "content": "Tes 1" }
```

#### Respon:
```json
{ "id": 1, "content": Tes 1 }
```

#### DELETE note
```text
DELETE http://localhost:8000/api/notes/1
```

#### Respon: 204 No Content

---

## 🖼️ Screenshots
### 📌 Validasi form
![validasi](docs/screenshots/validasi.png)
![validasi](docs/screenshots/img.png)

### 📌 Postman hasil API
![postman](docs/screenshots/GET.png)
![postman](docs/screenshots/POST.png)
![postman](docs/screenshots/DELETE.png)


### 📌 Halaman list kosong
![list kosong](docs/screenshots/list-kosong.png)

### 📌 Halaman list dengan 6 notes
![list notes](docs/screenshots/list-6notes.png)

