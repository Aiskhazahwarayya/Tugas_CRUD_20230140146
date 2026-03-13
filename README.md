# Tugas CRUD (KTP)

## API Endpoints

### 🔹 Create 
Endpoint : POST /ktp

Request Body :

```json
{
  "nomorKtp": "3200000000000001",
  "namaLengkap": "Aiskha Zahwa Rayya",
  "alamat": "Yogyakarta",
  "tanggalLahir": "2004-10-13",
  "jenisKelamin": "Perempuan"
}
```

Response Body (success) :

```JSON
{
  "data": {
    "alamat": "Yogyakarta",
    "id": 1,
    "jenisKelamin": "Perempuan",
    "namaLengkap": "Aiskha Zahwa Rayya",
    "nomorKtp": "3200000000000001",
    "tanggalLahir": "2004-10-13"
  },
  "status": "success"
}
```

![post.png](Screenshots/post.png)

### 🔹 Get

Endpoint : GET /ktp

Response Body (success) :

```json
{
  "data": [
    {
      "alamat": "Yogyakarta",
      "id": 1,
      "jenisKelamin": "Perempuan",
      "namaLengkap": "Aiskha Zahwa Rayya",
      "nomorKtp": "3200000000000001",
      "tanggalLahir": "2004-10-13"
    },
    {
      "alamat": "Lampung",
      "id": 2,
      "jenisKelamin": "Perempuan",
      "namaLengkap": "Klariza Luthfi Damara",
      "nomorKtp": "3200000000000002",
      "tanggalLahir": "1999-12-24"
    }
  ],
  "status": "success"
}
```

![getall.png](Screenshots/getall.png)

Endpoint : GET /ktp/{id}

Response Body (success) :

```json
{
    "data": {
    "alamat": "Lampung",
    "id": 2,
    "jenisKelamin": "Perempuan",
    "namaLengkap": "Klariza Luthfi Damara",
    "nomorKtp": "3200000000000002",
    "tanggalLahir": "1999-12-24"
},
    "status": "success"
}
```

![getid.png](Screenshots/getid.png)

### 🔹 Update 
Endpoint : PUT /ktp/{id}

Request Body :

```JSON
{
    "nomorKtp": "3200000000000002",
    "namaLengkap": "Klariza Luthfi Damara",
    "alamat": "Lampung Tengah",
    "tanggalLahir": "1999-12-24",
    "jenisKelamin": "Perempuan"
}
```

Response Body (success) :

```json
{
  "data": {
    "alamat": "Lampung Tengah",
    "id": 2,
    "jenisKelamin": "Perempuan",
    "namaLengkap": "Klariza Luthfi Damara",
    "nomorKtp": "3200000000000002",
    "tanggalLahir": "1999-12-24"
  },
  "status": "success"
}
```

![update.png](Screenshots/update.png)

### 🔹 Delete 
Endpoint : DELETE /ktp/{id}

Response Body (success) :

```json
{
    "status": "success delete KTP with id 2"
}
```

![delete.png](Screenshots/delete.png)

### 🔹Error 400 - Bad Request (NIK Duplikat)

Response Body :

```JSON
{
    "message": "Nomor KTP sudah terdaftar!",
    "status": "error"
}
```

![error.png](Screenshots/error.png)

### 🔹Error 404 - Not Found (ID Tidak Ditemukan)

Response Body (404 Not Found) :

```JSON
{
"message": "KTP not found",
"status": "error"
}
```

![error4.png](Screenshots/error4.png)

## Tampilan Website
![post2.png](Screenshots/post2.png)
![update2.png](Screenshots/update2.png)
![error2.png](Screenshots/error2.png)
![error3.png](Screenshots/error3.png)
![popup.png](Screenshots/popup.png)
![delete2.png](Screenshots/delete2.png)
![get.png](Screenshots/get.png)

## Database
![database.png](Screenshots/database.png)


