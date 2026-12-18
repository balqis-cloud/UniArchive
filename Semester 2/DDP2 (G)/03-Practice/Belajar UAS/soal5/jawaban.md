1. **Kelas `Card` Bersifat Immutable** 🔒
Buktinya ada pada penggunaan kata kunci `final` pada atribut `rank` dan `suit`. Ini berarti setelah nilai kartu diisi pertama kali (melalui *constructor*), nilainya terkunci secara permanen dan tidak bisa dimodifikasi lagi.

2. **Modifikasi `compareTo` untuk Kartu Ace** 🃏
Agar Ace mengalahkan King (dan kartu lainnya), kita menambahkan pengecekan khusus di awal metode: jika kartu kita adalah Ace dan lawan bukan, maka kita menang (`return 1`). Sebaliknya, jika lawan yang memiliki Ace dan kita bukan, kita kalah (`return -1`).

3. **Penggunaan Array vs ArrayList** 📦
Perbedaan ini sangat cocok dan konsisten dengan fungsinya. `Deck` (tumpukan kartu utuh) menggunakan **Array Primitif** karena ukuran maksimalnya sudah pasti dan tetap (52 kartu). Sementara itu, `Pile` (kartu di tangan/buangan) menggunakan **ArrayList** karena jumlah kartunya selalu bertambah dan berkurang secara fleksibel selama permainan.

4. **Penerapan Inheritance (Pewarisan)** 🧬
Kelas `Deck` dan `Pile` dijadikan *subclass* yang mewarisi *superclass* `CardCollection`. Pendekatan *inheritance* ini sangat tepat karena secara logika mereka memiliki hubungan **"adalah sebuah" (is-a)** (cth: Tumpukan Kartu *adalah sebuah* Koleksi Kartu), bukan sekadar hubungan "memiliki" (agregasi/komposisi).