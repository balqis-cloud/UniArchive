text = input("Masukkan sebuah string: ")

def countChar(kata):
    frekuensi = {} # key: value         # frekuensi = {"h": 1, "e": 4, "i": 1}
    for huruf in kata:
        if huruf in frekuensi:
            frekuensi[huruf] += 1
        else:
            frekuensi[huruf] = 1

    maks_karakter = ""
    maks_frekuensi = 0
    for karakter, jumlah in frekuensi.items():
        if jumlah > maks_frekuensi:
            maks_frekuensi = jumlah
            maks_karakter = karakter
    
    print(f"Karakter paling sering muncul adalah {maks_karakter} dengan {maks_frekuensi} kali kemunculan")

countChar(text)