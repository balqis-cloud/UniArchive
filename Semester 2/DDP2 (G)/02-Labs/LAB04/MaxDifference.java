import java.util.Scanner;

public class MaxDifference {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah elemen array: ");
        int ukuran = in.nextInt();

        int[] inputArray = new int[ukuran];
        System.out.println("Masukkan " + ukuran + " angka (pisahkan dengan enter):");
        for (int i = 0; i < ukuran; i++) {
            inputArray[i] = in.nextInt();
        }

        int hasil = maxDifference(inputArray);
        System.out.println("Selisih maksimum adalah: " + hasil);
    }

    public static int maxDifference(int[] arr) {
        // Mencegah error jika array kosong atau isinya kurang dari 2
        if (arr == null || arr.length < 2) {
            return 0;
        }

        // 1. Ingat nilai terkecil sejauh ini (Mulai dari elemen pertama)
        int minElement = arr[0];
        
        // 2. Ingat selisih terbesar sejauh ini (Mulai dari 0 sesuai instruksi soal)
        int maxDiff = 0; 

        // Mulai perulangan dari elemen kedua (index 1) hingga selesai
        for (int i = 1; i < arr.length; i++) {
            
            // Jika menemukan angka yang lebih kecil, jadikan dia patokan nilai terkecil baru
            if (arr[i] <= minElement) {
                minElement = arr[i];
            } 
            // Jika tidak, coba kurangi angka saat ini dengan nilai terkecil
            else {
                int diff = arr[i] - minElement;
                
                // Jika selisihnya lebih besar dari rekor kita, perbarui rekornya!
                if (diff > maxDiff) {
                    maxDiff = diff;
                }
            }
        }
        
        return maxDiff;
    }
}