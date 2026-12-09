# BALQIS RAIHANA 2506625981
# Kelas A
# Lab 06 -- 2025

def partition(array, low, high):
    """
    Fungsi ini melakukan partisi pada sub-array arr[low..high] menggunakan elemen pertama
    sebagai pivot. Proses partisi memindahkan elemen yang lebih besar dari pivot
    ke bagian kanan array, dan mengembalikan indeks posisi akhir pivot yang sudah
    berada pada posisi yang benar dalam proses QuickSort.

    Return: indeks posisi pivot setelah dipartisi.
    """

    # Terapkan algoritma skema partisi Lomuto yang sudah dijelaskan di soal
    pivot = array[low]
    i = low

    for j in range(low + 1, high + 1):
        if array[j] <= pivot:
            # Jika elemen di j <= pivot, tambahkan ke bagian kiri
            i += 1
            array[i], array[j] = array[j], array[i]  # Swap
    
    # Tempatkan pivot pada posisi yang benar
    array[i], array[low] = array[low], array[i]

    # Return posisi akhir pivot di array yang sudah dipartisi
    return i 

def quicksort(array, low, high):
    """
    Fungsi ini memilih pivot, mempartisi array ke dua bagian
    berdasarkan pivot tersebut, kemudian memanggil dirinya sendiri secara rekursif
    untuk mengurutkan kedua bagian tersebut hingga seluruh array terurut.
    """

    # Base case : ketika sub-array berukuran 0 atau 1 elemen (low >= high), 
    #             maka rekursi akan berhenti.
    #             Tidak perlu ada kode untuk menangani base case
    if low >= high: 
        return

    # Recursive case: 
    # Lengkapi kode untuk recursive case
    if low < high : # TIPS: kebalikan dari kondisi base case :)

        # Lakukan partisi pada array
        x = partition(array, low, high)

        # Lakukan sorting pada partisi pertama
        quicksort(array, low, x - 1)

        # Lakukan sorting pada partisi kedua
        quicksort(array, x + 1, high)

def main():
    
    print("============================")
    print("Implementation of QuickSort")
    print("============================\n")

    try:
        # Meminta file input dari user
        fileName = input("Masukkan nama file input: ")

        # Membuka dan membaca file input 
        openedFile = open(fileName, "r")

        # Meminta nama file output dari user
        output_fileName = input("Masukkan nama file output: ")

        # Membuat list berisi angka yang akan di-quicksort
        # NOTE: untuk setiap line, bersihkan terlebih dahulu "\n" di akhir line, lalu konversi ke tipe data yang sesuai
        a_list = []
        lines = openedFile.readlines()

        for i in lines:
            line = i.strip()
            a_list.append(int(line))

        # Mengurutkan array dengan quicksort
        print("\nMengurutkan array dengan QuickSort...\n")

        quicksort(a_list, 0, len(a_list) - 1)

        # Membuka file output dan menulis angka yang sudah diurutkan ke output file
        print("Proses pengurutan selesai!\nMenulis hasil ke file output...")
        
        outFile = open(output_fileName, "w")
        for num in a_list:
            outFile.write(str(num) + "\n")

        # Menutup input file dan output file (SKIP jika menggunakan with open)
        openedFile.close()
        outFile.close()

        print(f"\nHasil telah ditulis ke {output_fileName}")

    # Tangani error yang mungkin muncul
    except FileNotFoundError:
        print("File input tidak ditemukan")


# OPSIONAL : tes hasil quicksort untuk ukuran array kecil
def test():
    quicksort(array,low=0,high=8)
    print("Hasil sorting : ", array)
    if array == [1,2,5,6,7,7,9,10,15]:
        print("Array sudah terurut :). Coba urutkan file \"unsorted1mil.txt\" ")
    else:
        print("Array belum terurut :(. Periksa kembali kebenaran kode Anda")

# Menjalankan Program Utama
if __name__ == '__main__':
    # test() # uncomment/comment jika diperlukan
    main()

# Rate kesulitan Lab 6 dari 0(mudah)-10(sulit) 🙂: 1 mil