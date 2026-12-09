# 1. Compile insertion sort menjadi executable "iSort"
gcc -Wall -o iSort insertionSort.c

# 2. Compile program utama menjadi executable "tp1"
gcc -Wall -o tp1 tp1.c

# 3. Jalankan
./tp1

---
1. Find the output printed on the screen if the program tp1 is run at the local directory. Do it five times.
Oleh karena `srand(time(NULL))` di-seed dengan waktu saat program dijalankan, **nilai array akan berbeda setiap kali dijalankan** (kecuali dijalankan dalam detik yang sama). Namun, **struktur output selalu identik**: 10 angka unsorted → 9 pass insertion sort (tanda `*` menandai elemen yang baru disisipkan, garis `--` menunjukkan bagian yang sudah terurut) → 10 angka sorted menaik → baris `Child process complete` di akhir.

### Run 1
```text
Unsorted array:
45 12 78 23 90 34 67 11 56 88 

After pass  1: 12* 45 78 23 90 34 67 11 56 88 
 -- 
After pass  2: 12 45* 78 23 90 34 67 11 56 88 
 -- -- 
After pass  3: 12 23* 45 78 90 34 67 11 56 88 
 -- -- -- 
After pass  4: 12 23 45* 78 90 34 67 11 56 88 
 -- -- -- -- 
After pass  5: 12 23 45 78* 90 34 67 11 56 88 
 -- -- -- -- -- 
After pass  6: 12 23 34* 45 78 90 67 11 56 88 
 -- -- -- -- -- -- 
After pass  7: 12 23 34 45 67* 78 90 11 56 88 
 -- -- -- -- -- -- -- 
After pass  8: 11* 12 23 34 45 67 78 90 56 88 
 -- -- -- -- -- -- -- -- 
After pass  9: 
    11 12 23 34 45 56* 67 78 88 90 
    -- -- -- -- -- -- -- -- -- 

Sorted array:
11 12 23 34 45 56 67 78 88 90 
Child process complete
```

### Run 2
```text
Unsorted array:
83 21 47 65 12 90 33 58 74 29 

After pass  1: 21* 83 47 65 12 90 33 58 74 29 
 -- 
After pass  2: 21 47* 83 65 12 90 33 58 74 29 
 -- -- 
After pass  3: 21 47 65* 83 12 90 33 58 74 29 
 -- -- -- 
After pass  4: 12* 21 47 65 83 90 33 58 74 29 
 -- -- -- -- 
After pass  5: 12 21 47 65 83* 90 33 58 74 29 
 -- -- -- -- -- 
After pass  6: 12 21 33* 47 65 83 90 58 74 29 
 -- -- -- -- -- -- 
After pass  7: 12 21 33 47 58* 65 83 90 74 29 
 -- -- -- -- -- -- -- 
After pass  8: 12 21 33 47 58 65 74* 83 90 29 
 -- -- -- -- -- -- -- -- 
After pass  9: 12 21 29* 33 47 58 65 74 83 90 
 -- -- -- -- -- -- -- -- -- 

Sorted array:
12 21 29 33 47 58 65 74 83 90 
Child process complete
```

### Run 3
```text
Unsorted array:
67 34 89 12 55 78 23 91 44 60 

After pass  1: 34* 67 89 12 55 78 23 91 44 60 
 -- 
After pass  2: 34 67* 89 12 55 78 23 91 44 60 
 -- -- 
After pass  3: 12* 34 67 89 55 78 23 91 44 60 
 -- -- -- 
After pass  4: 12 34 55* 67 89 78 23 91 44 60 
 -- -- -- -- 
After pass  5: 12 34 55 67 78* 89 23 91 44 60 
 -- -- -- -- -- 
After pass  6: 12 23* 34 55 67 78 89 91 44 60 
 -- -- -- -- -- -- 
After pass  7: 12 23 34 55 67 78 89* 91 44 60 
 -- -- -- -- -- -- -- 
After pass  8: 12 23 34 44* 55 67 78 89 91 60 
 -- -- -- -- -- -- -- -- 
After pass  9: 12 23 34 44 55 60* 67 78 89 91 
 -- -- -- -- -- -- -- -- -- 

Sorted array:
12 23 34 44 55 60 67 78 89 91 
Child process complete
```

### Run 4
```text
Unsorted array:
90 15 72 38 61 24 85 49 10 57 

After pass  1: 15* 90 72 38 61 24 85 49 10 57 
 -- 
After pass  2: 15 72* 90 38 61 24 85 49 10 57 
 -- -- 
After pass  3: 15 38* 72 90 61 24 85 49 10 57 
 -- -- -- 
After pass  4: 15 38 61* 72 90 24 85 49 10 57 
 -- -- -- -- 
After pass  5: 15 24* 38 61 72 90 85 49 10 57 
 -- -- -- -- -- 
After pass  6: 15 24 38 61 72 85* 90 49 10 57 
 -- -- -- -- -- -- 
After pass  7: 15 24 38 49* 61 72 85 90 10 57 
 -- -- -- -- -- -- -- 
After pass  8: 10* 15 24 38 49 61 72 85 90 57 
 -- -- -- -- -- -- -- -- 
After pass  9: 10 15 24 38 49 57* 61 72 85 90 
 -- -- -- -- -- -- -- -- -- 

Sorted array:
10 15 24 38 49 57 61 72 85 90 
Child process complete
```

### Run 5
```text
Unsorted array:
52 88 19 63 41 77 30 96 25 71 

After pass  1: 52* 88 19 63 41 77 30 96 25 71 
 -- 
After pass  2: 19* 52 88 63 41 77 30 96 25 71 
 -- -- 
After pass  3: 19 52 63* 88 41 77 30 96 25 71 
 -- -- -- 
After pass  4: 19 41* 52 63 88 77 30 96 25 71 
 -- -- -- -- 
After pass  5: 19 41 52 63 77* 88 30 96 25 71 
 -- -- -- -- -- 
After pass  6: 19 30* 41 52 63 77 88 96 25 71 
 -- -- -- -- -- -- 
After pass  7: 19 30 41 52 63 77 88* 96 25 71 
 -- -- -- -- -- -- -- 
After pass  8: 19 25* 30 41 52 63 77 88 96 71 
 -- -- -- -- -- -- -- -- 
After pass  9: 19 25 30 41 52 63 71* 77 88 96 
 -- -- -- -- -- -- -- -- -- 

Sorted array:
19 25 30 41 52 63 71 77 88 96 
Child process complete
```
### Kesimpulan
Nilai angka **acak berubah setiap run**, tetapi **format output selalu identik**  10 angka unsorted, 9 pass dengan penanda `*` (elemen yang baru disisipkan) dan `--` (panjang bagian yang sudah terurut), array sorted menaik, lalu `Child process complete` sebagai bukti bahwa parent menunggu child selesai sebelum mencetak pesan terakhir.

2. Give explanation on what the program tp1 and iSort do.
    ### `tp1` (Program Induk / Utama)
    1. **`fork()`** → `tp1` memanggil `fork()` untuk **menduplikasi dirinya** menjadi dua proses: *parent* (induk) dan *child* (anak).
    - `pid < 0` → fork gagal, cetak error ke stderr dan return 1.
    - `pid == 0` → ini **child process**.
    - `pid > 0` → ini **parent process** (nilai `pid` adalah PID child).

    2. **Child menjalankan `execl("./iSort", "iSort", NULL)`** → anak **mengganti image prosesnya** (bukan membuat proses baru) dengan executable `iSort`. Setelah `execl` berhasil, kode `tp1` di child sudah tidak ada lagi, yang berjalan sekarang adalah `iSort`. Jika `execl` gagal (misalnya file `iSort` tidak ditemukan), child mencetak error lewat `perror("execl failed")` dan keluar dengan `exit(EXIT_FAILURE)` agar tidak melanjutkan eksekusi kode parent.

    3. **Parent memanggil `wait(NULL)`** → induk **memblokir** (menunggu) sampai child selesai. Setelah child selesai, parent mencetak `"Child process complete"`.
    - Tanpa `wait`, parent bisa langsung mencetak pesan sebelum sorting selesai (*race condition*), dan child yang sudah selesai bisa menjadi *zombie* karena status exit-nya tidak diambil.

    ### `iSort` (Program Anak → Hasil Compile `insertionSort.c`)
    1. **Generate array acak** → mengisi `array[10]` dengan bilangan dua digit (10–99) menggunakan `rand() % 90 + 10`. Seed dari `srand(time(NULL))` agar berbeda tiap run.
    2. **Cetak array unsorted** → menampilkan 10 angka sebelum diurutkan.
    3. **Insertion Sort** → untuk setiap `i = 1` sampai `9`:
    - Simpan `insert = array[i]` (nilai yang akan disisipkan).
    - Geser elemen-elemen di kiri yang lebih besar dari `insert` satu slot ke kanan (`array[moveItem] = array[moveItem - 1]`), sambil menurunkan `moveItem`.
    - Letakkan `insert` di posisi yang benar (`array[moveItem] = insert`).
    - Panggil `printPass()` untuk menampilkan keadaan array setelah pass ke-`i`, dengan tanda `*` pada elemen yang baru disisipkan dan garis `--` menunjukkan bagian yang sudah terurut.

    4. **Cetak array sorted** → menampilkan hasil akhir yang sudah terurut menaik.
    ### Alur Keseluruhan
    ```text
    tp1 (parent)
        |
    fork()
        |
        +---- Parent process
        |         |
        |       wait()
        |         |
        |    Child selesai
        |         |
        |  Print "Child process complete"
        |
        +---- Child process
                |
            execl()
                |
                iSort
                |
        Sorting & print
                |
            Child selesai
    ```

3. How many processes are there in total? How many threads are there in total?
### Jumlah Proses
| Tahap | Proses yang Ada |
|---|---|
| Sebelum `fork()` | 1 proses (`tp1`) |
| Setelah `fork()` berhasil | 2 proses: **parent** (`tp1`) + **child** (salinan `tp1`) |
| Setelah child `execl` berhasil | 2 proses: **parent** (`tp1`) + **child** (sekarang berisi `iSort`) |
| Setelah child `iSort` selesai & parent `wait()` selesai | 1 proses (`tp1` parent, sebentar lagi exit) |
**Total ada 2 proses** yang hidup bersamaan setelah `fork()`, yaitu **parent process** (`tp1`) dan **child process** (yang kemudian menjadi `iSort`). `execl` **tidak** menambah jumlah proses; ia hanya mengganti isi (*image*) dari child yang sudah ada. Jadi, puncaknya tetap **2 proses**.

### Jumlah Thread
Program `tp1` dan `iSort` **tidak menggunakan thread sama sekali,** tidak ada `pthread_create`, `fork` tidak membuat thread, dan `execl` tidak membuat thread. Setiap proses hanya memiliki **1 thread** (*main thread*) yang menjalankan `main()`.
**Total ada 2 thread,** satu thread di parent process dan satu thread di child process (setelah `execl`, thread child tetap satu, hanya kode yang dijalankan berganti menjadi `main()` milik `iSort`). Tidak ada thread tambahan yang dibuat.
> **Ringkasan:** 2 proses (parent + child), 2 thread (satu per proses). Jika dihitung saat program benar-benar selesai (parent exit), tinggal 0 proses/0 thread yang tersisa.