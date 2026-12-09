public class Main {
    public static void main(String[] args) {
        Circle c1 = new Circle(1.0, 3, 4);
        Translatable trans = c1;
        trans.moveX(1);

        Measurable m = new BankAccount(1000.);
        System.out.println(m.getValue());
        Circle c2 = new Circle(1.0, 1, 1);
        m = c2;
        System.out.println(m.getValue());
    }
    
}

/*
Diberikan sebuah list Measurable[] list = new Measurable[2];. Jika list [0]
diisi object Circle dan list[1] diisi objek BankAccount, jelaskan secara
singkat mengapa kita bisa memanggil metode getValue() pada keduanya tanpa
mengetahui tipe asli objek tersebut!
*/