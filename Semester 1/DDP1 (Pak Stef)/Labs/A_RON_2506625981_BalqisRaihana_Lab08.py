# BALQIS RAIHANA 2506625981
# Kelas A
# Lab 08 -- 2025 

import random
from datetime import datetime

class Player:
    def __init__(self, name):
        self.name = name  # Simpan nama pemain
        self.score = 0  # Tetapkan nilai awal skor
        self.start_time = datetime.now().strftime("%H:%M:%S")
        self.lives = 3  # Tetapkan jumlah nyawa awal

    def lose_life(self):
        # Kurangi jumlah nyawa pemain
        self.lives -= 1
        pass

    def add_score(self, points):
        # Tambahkan skor pemain dengan sejumlah nilai tertentu
        self.score += points
        pass

    def __str__(self):
        # Kembalikan string dengan format tampilan data pemain
        # Contoh format: "{nama} - Skor: {skor} - Mulai: {waktu}"
        return f"{self.name} - Skor: {self.score} - Mulai: {self.start_time}"


class PacilianBerhitung:
    def __init__(self):
        self.leaderboard = []  # Siapkan struktur data untuk menyimpan daftar pemain terbaik

    def start_game(self):
        print("\n=== Selamat datang di Pacilian Berhitung! ===")
        name = input("Masukkan nama pemain: ").strip()

        player = Player(name)
        print(f"Permainan dimulai! Kamu memiliki {player.lives} nyawa.")

        # Jalankan sesi permainan selama pemain masih memiliki nyawa
        while player.lives > 0:
            self.play_round(player)

        pass

        print(f"\nPermainan berakhir! Skor akhir: {player.score}")
        self.update_leaderboard(player)

    def play_round(self, player):
        a, b = random.randint(1,10), random.randint(1,10)  # Buat dua bilangan acak untuk soal
        operation = random.choice(['+', '-', '%', '*'])  # Pilih salah satu operasi acak (+, -, *, atau %)

        # Tentukan hasil dari operasi yang benar
        correct_answer =  eval(f"{a} {operation} {b}")

        answer = int(input(f"{a} {operation} {b} = "))  # Terima input jawaban dari pemain

        if answer == correct_answer:
            # Handle ketika jawaban benar
            print("Benar! +10 poin")
            player.add_score(10)
            pass
        else:
            # Handle ketika jawaban salah
            print(f"Salah! Jawaban benar: {correct_answer}")
            player.lose_life()
            print(f"Nyawa tersisa: {player.lives}")
            pass

    def update_leaderboard(self, player):
        # Tambahkan data pemain ke leaderboard dan urutkan berdasarkan skor
        # Simpan hanya 5 pemain dengan skor tertinggi
        self.leaderboard.append(player)
        self.leaderboard.sort(key = lambda a: a.score, reverse = True)
        self.leaderboard = self.leaderboard[:5]
        pass

    def show_leaderboard(self):
        print("\n=== LEADERBOARD ===")
        if not self.leaderboard:
            # Jika leaderboard kosong, tampilkan pesan yang sesuai
            print("Belum ada pemain di leaderboard.")
            pass

        # Tampilkan seluruh isi leaderboard
        for i in self.leaderboard:
            print(i)
        pass

    def menu(self):
        while True:
            print("\n=== MENU PACILIAN BERHITUNG ===")
            print("1. Bermain")
            print("2. Lihat Leaderboard")
            print("3. Keluar")

            choice = input("Pilih menu (1-3): ").strip()

            if choice == '1':
                # Arahkan ke proses permainan
                self.start_game()
                pass
            elif choice == '2':
                # Arahkan ke tampilan leaderboard
                self.show_leaderboard()
                pass
            elif choice == '3':
                # Lakukan handling akhir sebelum keluar
                print("Terima kasih telah bermain!")
                self.show_leaderboard()
                break
            else:
                print("Pilihan tidak valid. Silakan coba lagi.")


if __name__ == "__main__":
    game = PacilianBerhitung()
    game.menu()