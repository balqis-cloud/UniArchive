# Latihan: Loncat Batu Sungai

## Deskripsi Soal
Rangga sedang bermain gim petualangan. Di salah satu level, karakternya harus menyeberangi sungai dengan cara melompat dari satu batu ke batu lainnya.
Batu-batu tersusun berjajar dan diberi nomor dari 0 hingga N-1. Rangga memulai dari batu 0 dan harus sampai ke batu N-1 di seberang sungai.
Setiap batu ke- i memiliki nilai lompatan[i], yaitu jarak lompatan terjauh yang bisa dilakukan Rangga dari batu tersebut. Jika lompatan[i] = 3, maka dari batu ke-i Rangga bisa mendarat di batu i+1, i+2, atau i+3 (selama masih ada batunya, tidak melebihi N-1).
Sebuah jalur adalah urutan batu yang diinjak Rangga dari batu 0 sampai batu N-1. Dua jalur dianggap berbeda jika ada minimal satu batu yang diinjak pada salah satu jalur tapi tidak diinjak pada jalur lainnya.
Rangga penasaran, ada berapa banyak jalur berbeda yang bisa ia tempuh untuk menyeberang. Bantu dia menghitungnya!

## Format Masukan
N


lompatan(Batu 0) lompatan(Batu 1) ... lompatan(Batu N-1)

## Format Keluaran
Sebuah bilangan bulat yang menyatakan jumlah jalur berbeda dari batu 0 ke batu N-1.

### Batasan
2 ≤ N ≤ 1000


1 ≤ lompatan[i] ≤ N-1

### Contoh Masukan
6


2 3 1 2 2 1

### Contoh Keluaran
7

### Penjelasan
Batu-batu: 0 1 2 3 4 5


Batu 0 (lompatan=2) → bisa ke batu 1, 2


Batu 1 (lompatan=3) → bisa ke batu 2, 3, 4


Batu 2 (lompatan=1) → bisa ke batu 3


Batu 3 (lompatan=2) → bisa ke batu 4, 5


Batu 4 (lompatan=2) → bisa ke batu 5


Batu 5 → batu tujuan

Jalur-jalur yang mungkin:


0→1→2→3→4→5


0→1→2→3→5


0→1→3→4→5


0→1→3→5


0→1→4→5


0→2→3→4→5


0→2→3→5


Total: 7 jalur berbeda.