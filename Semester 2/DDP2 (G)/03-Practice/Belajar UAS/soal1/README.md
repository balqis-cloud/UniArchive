# Soal 1

Anda bekerja sebagai Staf IT di sebuah *meido kafe* bernama Le Soleil. Suatu hari, manajer dari Le Soleil meminta Anda untuk membuatkan sebuah aplikasi untuk menghasilkan daftar makanan, minuman, atau lagu yang disediakan oleh Le Soleil sebagai sebuah menu digital.

## Menu

Sebelum Anda dapat melayani pelanggan, Anda harus memasukkan *menu* yang dimiliki oleh Le Soleil. Le Soleil sudah menyediakan *menu* yang mereka sediakan di dalam berkas-berkas dengan ekstensi `.csv`. Berkas-berkas tersebut adalah `food.csv`, `beverage.csv`, dan `song.csv`. Setiap berkas merepresentasikan jenis hidangan atau layanan yang disediakan oleh Le Soleil yang dapat dipesan oleh pelanggan. Untuk menjadikan data pada berkas-berkas `.csv` tersebut menjadi objek `MenuItem` atau objek dari *subclass* dari `MenuItem`, Anda harus membaca masing-masing berkas `.csv` tersebut dan melakukan *parsing* dari data yang dibaca. Anda dapat menggunakan kode dari TP 10 untuk melakukan pembacaan berkas-berkas `.csv`. (Lihat kelas `CsvDataSeeder`)

Tentu saja setelah Anda berhasil membaca berkas-berkas `.csv` tersebut, Anda harus merancang dan mengimplementasikan kelas-kelas dan *interface*-*interface* yang Anda buat dan menjadikan masing-masing data dari hasil *parsing* berkas-berkas `.csv` menjadi objek. Manfaatkan kelas-kelas dan *interface*-*interface* yang Anda buat untuk menjadikan data-data hasil *parsing* berkas-berkas `.csv` menjadi objek.

### Makanan

Informasi mengenai makanan-makanan pada menu terdapat pada berkas `food.csv`. Masing-masing makanan pada menu memiliki informasi sebagai berikut:
- Nama makanan (tipe data : `String`)
- Harga makanan (dalam IDR) (tipe data : `double`)
- Deskripsi (tipe data : `String`)
- Bonus MeidoPointo (tipe data : `double`)

Informasi mengenai nama makanan, harga makanan, dan deskripsi dari makanan sudah disediakan di berkas `food.csv`. Setiap makanan memiliki bonus MeidoPointo yang nilainya sebesar 15% dari harga makanan. (Penjelasan mengenai MeidoPointo akan disampaikan pada bagian Layanan Karaoke dan perintah `ORDER (index)`)

### Minuman

Informasi mengenai minuman-minuman pada menu terdapat pada berkas `food.csv`. Masing-masing minuman pada menu memiliki informasi sebagai berikut:
- Nama minuman (tipe data : `String`)
- Harga minuman (dalam IDR) (tipe data : `double`)
- Deskripsi (tipe data : `String`)
- Bonus MeidoPointo (tipe data : `double`)

Setiap informasi di atas sudah disediakan di berkas `beverage.csv`. Perhatikan bahwa tidak seperti makanan, nilai dari bonus MeidoPointo sudah disediakan di berkas `beverage.csv` (Penjelasan mengenai MeidoPointo akan disampaikan pada bagian Layanan Karaoke dan perintah `ORDER (index)`).

### Layanan Karaoke

Le Soleil menyediakan layanan karaoke. Terdapat beberapa lagu yang disediakan oleh Le Soleil yang dapat diputar oleh pelanggan. Informasi mengenai lagu-lagu pada menu terdapat pada berkas `song.csv`. Masing-masing lagu pada menu memiliki informasi sebagai berikut:
- Nama lagu (tipe data : `String`)
- Nama penyanyi/*artist* (tipe data : `String`)
- Album (tipe data : `String`)
- Harga lagu (dalam MeidoPointo)

Setiap informasi di atas sudah disediakan di berkas `song.csv`. Perhatikan bahwa harga untuk memutar lagu pada layanan karaoke menggunakan satuan MeidoPointo, tidak seperti makanan dan minuman yang menggunakan satuan IDR. 

## Input dari Pengguna

Untuk soal ini, Anda harus mengimplementasikan satu perintah, yaitu `MENU_LIST`

### "MENU_LIST"

Perintah ini dipanggil oleh pengguna jika pengguna ingin melihat semua makanan, minuman, dan lagu yang terdapat pada menu. Perintah ini sudah diimplementasikan oleh rekan Anda sebelumnya namun implementasi tersebut membutuhkan implementasi dari metode `getInfoConcise()` yang terdapat pada kelas `MenuItem` (atau *inteface* `MenuItem`, jika Anda mengubah kelas tersebut menjadi *interface*).

Untuk makanan dan minuman, metode `getInfoConcise()` akan mengembalikan sebuah `String` sebagai berikut :
```
<nama makanan/minuman> | Harga : <harga> IDR | Bonus : <bonus MeidoPointo> MeidoPointo
```

Contoh untuk minuman:
- nama : Hot Cocoa
- harga : 10000.0
- bonus MeidoPonto : 2000.0

`getInfoConcise()` akan mengembalikan : 
```
Hot Cocoa | Harga : 10000.0 IDR | Bonus : 2000.0 MeidoPointo
```

Untuk lagu, metode `getInfoConcise()` akan mengembalikan sebuah `String` sebagai berikut :
```
<nama lagu> | Harga : <harga> MeidoPointo
```

Contoh :
- nama : Baka Mitai
- harga : 3000.0

`getInfoConcise()` akan mengembalikan : 
```
Baka Mitai | Harga : 3000.0 MeidoPointo
```

## To Do Soal 1

- [ ] Merancang kelas-kelas dan *interface*-*interface* yang dibutuhkan dan mengimplementasikan kelas-kelas dan *interface*-*interface* tersebut
- [ ] Mengimplementasikan metode `getInfoConcise()` pada kelas-kelas yang dibuat untuk perintah `MENU_LIST`
- [ ] Membuat hasil *parsing* dari berkas-berkas `.csv` menjadi objek dengan memanfaatkan kelas-kelas dan *interface*-*interface* yang telah dibuat
- [ ] Membuat program untuk menghasilkan menu dari berkas `.csv` (Hint : Anda dapat menggunakan kode dari TP 10 untuk membaca berkas `.csv`) (Lihat kelas `CsvDataSeeder`)
- [ ] Perhatikan penerapan exception handler dan prinsip Object Oriented dalam pembuatan program. 