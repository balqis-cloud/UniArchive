import java.util.Scanner;

public class Soal1 {

    static String[] months = {"Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember"};
    
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        boolean monthValid = true;
        while (monthValid) {

            System.out.print("Masukkan Bulan (1-12): ");
            int month = input.nextInt();

            System.out.print("Masukkan Tahun: ");
            int year = input.nextInt();

            if (month < 1 || month > 12) {
                System.out.printf("Bulan Tidak Valid %d memiliki 0 hari", year);
                monthValid = false;
            } else {
                System.out.printf("%s %d memiliki %d hari", getMonthName(month), year, getDaysInMonth(month, year));
                monthValid = false;
            }
        }

        input.close();
    }

    //TODO:Complete this method
    public static boolean isLeapYear(int year) {
        if (year%4 == 0 && year%100 != 0 || year%400 == 0){
            return true;
        }
        return false;
    }

    //TODO: Complete this method
    public static String getMonthName(int month) {
        return months[month-1];
    }

    //TODO:Complete this method
    public static int getDaysInMonth(int month, int year) {
        if (month == 2 && isLeapYear(year)) {
            return 29;
        } else if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12) {
            return 31;
        } else if (month ==2) {
            return 28;
        }else {
            return 30;
        }
    }
}