import java.util.Scanner;

public class No4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan koordinat (x1, y1): ");
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();

        System.out.print("Masukkan koordinat (x2, y2): ");
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();

        // 1. Pastikan x1 < x2, jika tidak tukar
        if (x1 > x2) {
            double temp = x2;
            x2 = x1;
            x1 = temp;

            double temp2 = y2;
            y2 = y1;
            y1 = temp2;
        }

        // Hitung gradien awal
        double m = (y2 - y1) / (x2 - x1);
        boolean isSteep = false;

        // 2. Jika |m| > 1, tukar peran x dan y
        if (Math.abs(m) > 1) {
            isSteep = true;
            
            // Tukar x1 dengan y1
            double temp = x1;
            x1 = y1;
            y1 = temp;
            
            // Tukar x2 dengan y2
            double temp2 = x2;
            x2 = y2;
            y2 = temp2;
        }
        
        // Pastikan x1 < x2 lagi setelah penukaran
        if (x1 > x2) {
            double temp = x2;
            x2 = x1;
            x1 = temp;

            double temp2 = y2;
            y2 = y1;
            y1 = temp2;
        }
        
        // Hitung ulang gradien setelah penukaran
        m = (y2 - y1) / (x2 - x1);
        
        // Ukuran kanvas
        int canvasWidth = 40;
        int canvasHeight = 20;
        
        // Buat array 2D untuk menyimpan titik-titik garis
        // 0 = kosong, 1 = garis
        int[][] canvas = new int[canvasHeight][canvasWidth];
        
        // 3. Hitung titik-titik garis menggunakan algoritma DDA
        double x = x1;
        
        for (int i = 0; i <= (int)(x2 - x1); i++) {
            // Hitung y berdasarkan persamaan garis y = m * (x - x1) + y1
            double y = m * (x - x1) + y1;
            
            // Bulatkan ke integer terdekat
            int yInt = (int) Math.round(y);
            int xInt = (int) Math.round(x);
            
            // Simpan titik ke canvas
            if (isSteep) {
                // Jika steep, koordinat sudah ditukar, jadi sekarang (y, x) adalah (x, y) asli
                if (yInt >= 0 && yInt < canvasHeight && xInt >= 0 && xInt < canvasWidth) {
                    canvas[xInt][yInt] = 1; // Perhatikan: baris = yInt, kolom = xInt
                }
            } else {
                // Normal, (x, y) adalah (x, y) asli
                if (xInt >= 0 && xInt < canvasWidth && yInt >= 0 && yInt < canvasHeight) {
                    canvas[yInt][xInt] = 1;
                }
            }
            
            x += 1;
        }
        
        // 4. Gambar kanvas
        for (int baris = 0; baris < canvasHeight; baris++) {
            for (int kolom = 0; kolom < canvasWidth; kolom++) {
                if (canvas[baris][kolom] == 1) {
                    System.out.print('■');
                } else {
                    System.out.print('·');
                }
            }
            System.out.println();
        }
        
        input.close();
    }
}