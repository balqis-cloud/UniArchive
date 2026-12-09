# BALQIS RAIHANA 2506625981
# Kelas A
# Lab 03 -- 2025 

# Fungsi untuk menerima angka line dan string line dari sebuah text file
def lineNumber(number, string):
    string = string.strip()  # hapus newline pada awal/akhir line
    number = f"{number:03d}"  # format angka jadi 3 digit
    return f"{number}. {string}"  # gabungkan nomor dan teks 

# Menjalankan fungsi main
def main():
    # Header
    print('Lab 03 -- DDP1 -- 2025')

    while True:
        try:
            namaFile = input("Input file name: ")
            file = open(namaFile, "r", encoding = "utf-8") # Minta nama file input, buka file input untuk membaca teks dengan format UTF-8
            break

        # Memeriksa adanya file atau tidak
        except FileNotFoundError:
            print("The file is not exist")

        # Melakukan permintaan ulang untuk keyboard interrupt
        except KeyboardInterrupt:
            print("Keyboard is Interrupted, cannot open the file, please try again")
    
        # Melakukan permintaan ulang pada kondisi error lainnya
        except:
            print("Something's wrong, cannot open the file, please try again")
   
    # Minta nama file output, buka file output untuk menulis
    output = input("Output file name: ")
    fileOutput = open(output, "w", encoding = "utf-8")

    # Membaca semua baris dari file input
    lines = file.readlines()

    # Ambil judul dari baris pertama (hilangkan newline)
    title = lines[0].strip()

    # Variabel menampung jumlah huruf, digit, dan kemunculan judul
    total_letters = 0
    total_digit_decimal = 0
    title_count = 0

    # Variabel untuk counter nomor baris 
    line_number = 1

    # Melakukan loop untuk setiap line file input
    for line in lines:
        print(lineNumber(line_number, line), file = fileOutput)
        # Hitung huruf dan digit
        for i in line:
            if i.isalpha(): # Cek alphabet
                total_letters += 1
            elif i.isdigit(): # Cek angka
                total_digit_decimal += 1
                
        # Hitung kemunculan judul
        if True:
            line_nonkapital = line.lower()
            title_nonkapital = title.lower()
            title_count += line_nonkapital.count(title_nonkapital)
        line_number += 1

    # Rangkuman akhir pada file output
    print(f"\nThe total number of letters in the file {namaFile} is {total_letters}.", file = fileOutput)
    print(f"The total number of digit decimal in the file {namaFile} is {total_digit_decimal}.", file = fileOutput)
    print(f"The title \"{title}\" appears {title_count} times in the lyrics.", file = fileOutput, end = " ")

    # Footer
    print('End of program')

if __name__ == '__main__':
    main()