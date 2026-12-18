import java.util.Scanner;

public class No2 {
    public static void main (String[] args){
        Scanner obj = new Scanner(System.in);

        double harga = 1, rataHarga = 0, hargaTotal = 0;
        int i = 1, jumlahBarang = 0;

        while (harga != 0){
            System.out.print("Masukkan harga barang " + i + ": (ketik 0 untuk selesai) : ");
            harga = obj.nextInt();

            hargaTotal += harga;

            if (harga == 0){
                break;
            } else {
                jumlahBarang++;
            }
            i++;
        }    
        
        rataHarga = hargaTotal / jumlahBarang;

        System.out.println("Total Belanja : Rp " + hargaTotal);
        System.out.println("Jumlah Barang : " + jumlahBarang);
        System.out.println("Rata-rata Harga : Rp " + rataHarga);

        obj.close();
    }
}