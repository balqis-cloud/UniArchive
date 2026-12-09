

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