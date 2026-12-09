# BALQIS RAIHANA 2506625981
# Kelas A
# Lab 04 -- 2025 

def average(scores):
    """
    Menghitung rata-rata dari daftar nilai (list of int).
    Jika daftar kosong, hasilnya 0.0 agar tidak error pembagian dengan 
nol.

    Contoh:
    --------
    >>> average ([80, 90, 100])
    90.0

    >>> average ([60, 70])
    65.0

    >>> average ([])
    0.0
    """
    if scores: # jika list tidak kosong
        jumlah = sum(scores)
        return jumlah / len(scores)
    else:
        return 0.0

def build_mahasiswa_from_txt(path):
    """
    Membaca file txt yang berisi data mahasiswa.

      Format file (setiap baris):
        Nama nilai1 nilai2 ... nilaiN
    
      Contoh isi file:
        Andi 90 90 100 90 90
        Budi 70 70 70 70 70

      Output (return) berupa list of tuple:
        [ 
            ("Andi", (90, 90, 100, 90, 90)),
            ("Budi", (70, 70, 70, 70, 70))
        ]
    """
    mahasiswa = []

    f = open(path, "r")
    lines = f.readlines() # baca file dan simpan seluruh baris
    f.close()

    for line in lines:
        line = line.strip() # bersihkan baris dari \n di awal dan akhir

        parts = line.split() # pecah baris jadi beberapa bagian
        name = parts[0] # ambil nama
        raw_scores = parts[1:] #sisanya nilai

        scores_list = []
        try:
            for x in raw_scores:
                val = int(x) # ubah menjadi integer
                scores_list.append(val)
        except ValueError: # handle jika bukan integer
            print(f"'{x}' tidak valid.")
            continue

        mahasiswa.append((name, tuple(scores_list)))
    
    return mahasiswa

def rank_mahasiswa(mahasiswa, k):
    """
    Mengembalikan daftar mahasiswa dengan rata-rata nilai tertinggi
sebanyak k.

    Contoh:
    --------
    Input data mahasiswa:
        [("Andi", (80,90,85)), ("Budi", (70,75,72)), ("Citra", (90,
    88, 92))]
        Dengan k = 2

        Output (list):
        [
            ("Citra", 90.0, (90,88,92)),
            ("Andi", 85.5, (80,90,85))
        ]
    """
    with_avgs = []
    for name, scores in mahasiswa:
        avg = round(sum(scores) / len(scores), 2) # cari nilai rata-rata, bulatkan 2 angka di belakang koma
        with_avgs.append((name, avg, scores))
    
    ranked = sorted(with_avgs, key = lambda r : (-r[1], r[0]))
    return ranked[:k]

def print_peringkat(mahasiswa, k):
    """
    Menampilkan peringkat mahasiswa ke layar (terminal).

    Contoh:
    --------
    Input data mahasiswa:
        [("Andi", (90,90,100)), ("Budi", (70,70,70))]
    Dengan k = 1

    Output yang ditampilkan:
        === Peringkat ===
        1) Andi - avg 93.33 - nilai: (90,90,100)
    """
    winners = rank_mahasiswa(mahasiswa, k) # mendapatkan daftar mahasiswa yang sudah terurut

    print("\n=== Peringkat ===")
    i = 1 # untuk penomoran
    for name, avg, scores in winners:
        print(f"{i}) {name} - avg {avg} - nilai: {scores}") # cetak baris sesuai format
        i += 1
    print()

def save_txt(mahasiswa, path):
    """
    """
    total = len(mahasiswa) # jumlah mahasiswa
    ranked = rank_mahasiswa(mahasiswa, total) # daftar mahasiswa yang sudah diurutkan

    output_file = open(path, "w") # buka file output
    output_file.write("=== Peringkat Mahasiswa ===\n")
    i = 1 # untuk penomoran
    for name, avg, scores in ranked:
        output_file.write(f"{i}) {name} - avg: {avg} - nilai: {scores}\n") # tulis baris sesuai format
        i += 1
    output_file.close()

    print(f"Tersimpan ke {path}\n")

def main():
    path = input("Masukkan nama file data mahasiswa (contoh: data.txt): ").strip()
    try:
        mahasiswa = build_mahasiswa_from_txt(path)
    except FileNotFoundError:
        print(f"File '{path}' tidak ditemukan.")
        return
    
    while True:
        print("Menu:")
        print("1) Lihat 3 Besar")
        print("2) Lihat N Besar")
        print("3) Simpan ke dalam txt")
        print("4) Keluar")
        choice = input("Pilih [1-4]: ").strip()

        if choice == "1":
            print_peringkat(mahasiswa, 3) # cetak peringkat 3 terbesar
        elif choice == "2":
            raw = input("Masukkan N: ").strip()
            try:
                k = int(raw) # ubah ke integer
                if k <= 0:
                    print("N harus > 0") # cetak pesan error
                    continue
            except ValueError:
                print("N harus angka.") # cetak pesan error
                continue
            print_peringkat(mahasiswa, k) # cetak peringkat N besar
        elif choice == "3":
            path_out = input("Nama file (kosong =  ranking.txt)").strip()
            if path_out == "":
                path_out = "ranking.txt"
            save_txt(mahasiswa, path_out) # tulis peringkat mahasiswa ke dalam file
        elif choice == "4":
            print("Selesai. Terima kasih!") # cetak pesan selesai
            break
        else:
            print("Pilihan tidak dikenal.") # cetak pesan error

if __name__ == "__main__":
    main()