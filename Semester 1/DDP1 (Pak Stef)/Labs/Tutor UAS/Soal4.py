class Produk:
    def __init__(self, nama, harga):
        self.__nama = nama
        self.__harga = harga

    def get_nama(self):
        return self.__nama

    def get_harga(self):
        return self.__harga


class KeranjangBelanja:
    def __init__(self):
        self.__daftar_produk = []

    def tambah_produk(self, produk):
        self.__daftar_produk.append(produk)

    def total_harga(self):
        total = 0
        for produk in self.__daftar_produk:
            total += produk.get_harga()
        return total

    def termahal(self):
        if not self.__daftar_produk:
            return None
        termahal = self.__daftar_produk[0]
        for produk in self.__daftar_produk:
            if produk.get_harga() > termahal.get_harga():
                termahal = produk
        return termahal


def main():
    # Contoh penggunaan
    p1 = Produk("Shampoo", 5000)
    p2 = Produk("Mie Instan", 4000)
    p3 = Produk("Kopi Bubuk", 10000)

    print(p2.get_nama())   # Mie Instan
    print(p2.get_harga())  # 4000

    cart = KeranjangBelanja()
    cart.tambah_produk(p1)
    cart.tambah_produk(p2)
    cart.tambah_produk(p3)

    print(cart.total_harga())   # 19000
    termahal = cart.termahal()
    print(termahal.get_nama())  # Kopi Bubuk


if __name__ == "__main__":
    main()