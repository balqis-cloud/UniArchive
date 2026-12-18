public class ExceptionPuzzle {
    public static void main(String[] args) {
        try {
            m1();
        } catch (Exception e) {
            System.out.print(" UYEE");
        }
    }

    public static void m1() throws NullPointerException { // Soal A
        try {
            m2();
        } catch (NullPointerException e) {
            System.out.print(" FASILKOM");
            throw new RuntimeException();
        } finally {
            System.out.print(" BANGET");
        }
    }

    public static void m2() {
        try {
            m3();
        } catch (IndexOutOfBoundsException e) { // Soal B
            System.out.print(" CINTA");
            // Sesuatu harus dilakukan di sini agar lanjut ke m1
            throw new NullPointerException();
        }
    }

    public static void m3() {
        try {
            System.out.print("SAYA");
            m4();
        } catch (ArithmeticException e) {
            // Logic catch
        } finally {
            // Logic finally
        }
    }

    public static void m4() {
        // Pemicu pertama harus ada di sini
        throw new IndexOutOfBoundsException(); // Soal C
        }
}