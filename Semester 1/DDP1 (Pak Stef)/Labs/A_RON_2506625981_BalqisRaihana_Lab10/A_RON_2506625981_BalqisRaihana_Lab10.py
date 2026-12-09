# BALQIS RAIHANA 2506625981
# Kelas A
# Lab 10 -- 2025 

import pandas as pd
import matplotlib.pyplot as plt
from tkinter import Tk, Button, Label, messagebox, Frame

FILE_PATH = "data_nilai.csv"

def konversi_grade(nilai):
    if nilai >= 3.00:
        return "A"
    elif nilai >= 2.85:
        return "A-"
    elif nilai >= 2.70:
        return "B+"
    elif nilai >= 2.50:
        return "B"
    elif nilai >= 2.30:
        return "B-"
    elif nilai >= 2.15:
        return "C+"
    elif nilai >= 2.00:
        return "C"
    elif nilai >= 1.45:
        return "D"
    else:
        return "E"

class VisualisasiNilai:
    def __init__(self, root):
        self.root = root
        self.root.title("Visualisasi Nilai Mahasiswa")
        self.root.geometry("480x400")

        # Konfigurasi warna widget
        background_color = "gray"

        self.root.configure(bg=background_color) 

        Label(
            root,
            text="VISUALISASI NILAI MAHASISWA",
            font=("Arial", 14, "bold"),
            fg="yellow",
            bg="gray"
        ).pack(pady=(50,0))

        btn_frame = Frame(root, background=background_color) # Frame untuk button
        btn_frame.pack(pady=5, fill="x", expand=True)

        Button(btn_frame, text="Distribusi Nilai Akhir",
            bg="navy", fg="white", 
            height=2, command=self.distribusi_nilai).pack(fill="x", padx=40, pady=5)

        Button(btn_frame, text="Rata-rata Komponen",
            bg="navy", fg="white", 
            height=2, command=self.rata_rata).pack(fill="x", padx=40, pady=5)

        Button(btn_frame, text="Hubungan Nilai UTS dan UAS",
            bg="navy", fg="white", 
            height=2, command=self.scatter).pack(fill="x", padx=40, pady=5)

        Button(btn_frame, text="Boxplot Komponen Nilai",
            bg="navy", fg="white", 
            height=2, command=self.boxplot).pack(fill="x", padx=40, pady=5)

        Button(btn_frame, text="Distribusi Grade dan Kelulusan",
            bg="navy", fg="white", 
            height=2, command=self.distribusi_grade).pack(fill="x", padx=40, pady=5)   
        
        self.load_data()

    def load_data(self):
        try:
            self.df = pd.read_csv(FILE_PATH)
            self.df["Grade"] = self.df["NilaiAkhir"].apply(konversi_grade) # Menambahkan kolom Grade
        except:
            messagebox.showerror("Error", "File rekap_nilai.csv tidak ditemukan!")
            self.root.destroy()

    # 1. Histogram Nilai Akhir
    def distribusi_nilai(self):
        data_nilai_akhir = self.df["NilaiAkhir"] # gunakan untuk mengisi argumen pertama pada plt.hist

        plt.figure()           # Membuat jendela/figure baru untuk plot.
        plt.hist(data_nilai_akhir, bins=20, edgecolor='black', alpha=0.7)    # Membuat histogram berdasarkan data nilai akhir
        plt.title("Distribusi Nilai Akhir Mahasiswa")         # Memberi judul 
        plt.xlabel("Nilai Akhir")        # Memberi label sumbu X
        plt.ylabel("Jumlah Mahasiswa")        # Memberi label sumbu Y
        plt.grid(axis='y', alpha=0.5)   # Menampilkan garis bantu horizontal
        plt.show()      # Menampilkan plot

    # 2. Bar chart rata-rata komponen nilai
    def rata_rata(self):
        data = self.df[["UAS", "UTS", "Kuis", "Lab", "Tugas", "NilaiAkhir"]].mean() # Menghitung rata-rata setiap komponen
        
        labels = data.index  # Label sumbu X (nama komponen)
        values = data.values # Tinggi batang (nilai)

        colors = ["#1ABC9C", "#3498DB", "#9B59B6", "#E67E22", "#E74C3C", "#2ECC71"]

        # Buatlah bar plot untuk rata-rata komponen nilai
        # HINT: gunakan plt.bar(...) -> argumen pertama adalah label, argumen kedua adalah nilainya
        plt.title("Rata-rata Setiap Komponen Nilai")
        plt.bar(data.index, values, color=colors)
        plt.show()

    # 3. Scatter UTS dan UAS
    def scatter(self):
        data_uts = self.df["UTS"] # data untuk sumbu X pada scatter
        data_uas = self.df["UAS"] # data untuk sumbu Y pada scatter
        data_nilai_akhir = self.df['NilaiAkhir'] # gunakan ini sebagai argumen pada parameter c di scatter

        # Buatlah scatter plot untuk UTS dan UAS, di mana warna tiap titik merepresentasikan nilai akhir siswa.
        plt.figure()
        scatter_plot = plt.scatter(data_uts, data_uas, c=data_nilai_akhir, cmap="inferno") # contoh pilihan cmap: 'viridis', 'plasma', 'inferno', 'magma', 'cividis'
        plt.title("Hubungan Nilai UTS dan UAS")
        plt.xlabel("UTS")
        plt.ylabel("UAS")
        plt.grid(alpha=0.5)

        # Menambahkan garis tren 
        m = ((data_uts - data_uts.mean()) * (data_uas - data_uas.mean())).sum() / ((data_uts - data_uts.mean())**2).sum()
        b = data_uas.mean() - m * data_uts.mean()

        plt.plot(data_uts, m*data_uts + b, color='black', linestyle=':', label='Trend Line')

        # Tampilkan korelasi di pojok kanan atas dengan kotak
        r = data_uts.corr(data_uas)         # Menghitung korelasi

        plt.text(0.95, 0.05, f"r = {r:.2f}", 
             transform=plt.gca().transAxes,
             fontsize=12, color='black',
             ha='right', va='bottom',
             bbox=dict(boxstyle="round,pad=0.3", facecolor="white", alpha=0.7))

        # Tambahkan colorbar
        cbar = plt.colorbar(scatter_plot)
        cbar.set_label('Nilai Akhir')
        plt.show()

    # 4. Boxplot nilai per komponen
    def boxplot(self):
        komponen_nilai = ["UAS", "UTS", "Kuis", "Lab", "Tugas"] # gunakan ini sebagai argumen pada parameter tick_labels di boxplot
        data_boxplot = [self.df[kolom] for kolom in komponen_nilai]

        box = plt.boxplot(data_boxplot, labels=komponen_nilai, patch_artist=True)

        colors = ["#3498DB", "#9B59B6", "#1ABC9C", "#E67E22", "#E74C3C"]

        for patch, color in zip(box["boxes"], colors):
            patch.set_facecolor(color)

        # Buatlah box plot yang menunjukkan hubungan antara nilai UTS dan nilai UAS
        # menggunakan plt.boxplot(...), isi argumen pertama dengan data yang ingin ditampilkan.
        plt.boxplot(data_boxplot, labels=komponen_nilai)
        plt.title("Sebaran Nilai Setiap Komponen")
        plt.ylabel("Nilai")
        plt.show()

    # 5. Distribusi Grade dan Status Kelulusan
    def distribusi_grade(self):
        
        # Membuat figure dengan 2 subplot; ax1 adalah subplot kiri dan ax2 adalah subplot kanan
        fig, (ax1, ax2) = plt.subplots(1, 2)
        fig.suptitle("Distribusi Grade dan Kelulusan Mahasiswa", fontsize=15)

        # Subplot kiri: Grade

        # Menghitung jumlah mahasiswa untuk setiap grade
        grade_label = ["A", "A-", "B+", "B", "B-", "C+", "C", "D", "E"]      # gunakan sebagai label sumbu x
        grade_count = [ (self.df["Grade"] == g).sum() for g in grade_label ] # gunakan sebagai tinggi bar

        colors = ["#1ABC9C", "#3498DB", "#9B59B6", "#E67E22", "#E74C3C", "#2ECC71"]

        # Lengkapi kode berikut untuk membuat bar plot distribusi grade
        ax1.bar(grade_label, grade_count, color=colors)
        ax1.set_title("Distribusi Grade")
        ax1.set_xlabel("Grade")
        ax1.set_ylabel("Jumlah Mahasiswa")
        ax1.grid(axis="y", alpha = 0.5)

        # Subplot kanan: Kelulusan

        # Menghitung jumlah mahasiswa yang lulus dan tidak lulus
        lulus = (self.df["NilaiAkhir"] >= 2.0).sum()
        tidak_lulus = (self.df["NilaiAkhir"] < 2.0).sum()

        # Lengkapi kode berikut untuk membuat pie chart kelulusan
        ax2.pie(
            [lulus, tidak_lulus],            # list berisi jumlah lulus dan tidak lulus
            labels=["Lulus", "Tidak Lulus"],     # Label sesuai urutan data
            autopct="%1.1f%%",     # Menampilkan persentase dengan 1 angka di belakang koma.
            explode=(0.05, 0),     # Memisahkan bagian "Lulus"
            colors=["#B5DAFE", "#D8D7BF"],        # memilih warna tiap bagian (ubah sesuai preferensi)
            shadow=False           # Set True kalau ingin ada efek bayangan
        )
        ax2.set_title("Status Kelulusan")

        plt.tight_layout() # menyesuaikan jarak antar subplot, margin, dan padding
        plt.show()

if __name__ == "__main__":
    root = Tk()
    app = VisualisasiNilai(root)
    root.mainloop()

# TODO : 
# Pesan dan Kesan Sesi Lab DDP1 selama 1 semester :D
# JUJURRRR, SERUU. TAPIIII EMANG HARUS TETEP LATIHAN MULUUUUU. 
# SEMOGA DDP2 SAMA DOSEN DAN KAKAK-KAKAK ASDOS BAIK LAGIIII DAN NIlAI UAS MEMUASKAN