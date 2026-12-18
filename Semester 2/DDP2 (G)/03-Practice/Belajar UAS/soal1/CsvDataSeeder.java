import java.util.List;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CsvDataSeeder implements DataSeeder {

    /**
     * Method ini untuk membaca file .csv dan melakukan konversi
     * data yang dibaca menjadi string-string yang sudah dilakukan tokenisasi
     * Notes :
     *  * Anda dapat melihat dan menggunakan kode dari TP 10
     *  * Anda dapat 
     * @param fileName nama file dengan ekstensi .csv
     * @return list dari array of string yang berisi
    */
    public List<String[]> convertCsvToList(String fileName){
        List<String[]> list = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            br.readLine();
            while ((line = br.readLine()) != null) {
                list.add(line.split(","));
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca file: " + e.getMessage());
        }

        return list;
    }

    @Override
    public List<String[]> seedSongData(){
        return this.convertCsvToList("song.csv");
    }

    @Override
    public List<String[]> seedFoodData() {
        return this.convertCsvToList("food.csv");
    }

    @Override
    public List<String[]> seedBeverageData() {
        return this.convertCsvToList("beverage.csv");
    }
}
