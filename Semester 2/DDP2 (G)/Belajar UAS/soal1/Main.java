import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Main {
	/*
	* Menyediakan data dengan membaca dan memproses file .csv
	* uncomment baris kode di bawah jika implementasi membaca
	* dan memproses file .csv sudah selesai
	*/
	// private static DataSeeder seeder = new CsvDataSeeder();

	/*
	* Menyediakan data secara hardcode
	* comment baris kode di bawah jika implementasi membaca
	* dan memproses file .csv sudah selesai
	*/
	
	//private static DataSeeder seeder = new HardcodeDataSeeder();
	private static DataSeeder seeder = new CsvDataSeeder();

	public static void main(String[] args){
		List<MenuItem> menu = generateMenu();
		Scanner in = new Scanner(System.in);
		// silahkan tambahkan variabel-variabel lain disini jika dibutuhkan
		
		// Silahkan atur juga agar bisa mengakhiri program dengan baik.
		System.out.print("Tuliskan perintah (contoh: MENU_LIST): ");		

		while(in.hasNextLine()){
			StringTokenizer st = new StringTokenizer(in.nextLine());
			String command = st.nextToken();

			if(command.equalsIgnoreCase("MENU_LIST")){
				// implementasi kode ini sudah dibuat
				// silahkan implementasi method MenuItem.getInfoConcise()
				int length = menu.size();
				for(int i = 0; i < length; i++){
					MenuItem item = menu.get(i);
					String info = String.format("%d. %s", i, item.getInfoConcise());
					System.out.println(info);
				}

			} else {
				System.out.println("Perintah tidak dikenal");
			}
		}
		
		in.close();

	}

	public static List<MenuItem> generateMenu(){
		List<MenuItem> menu = new ArrayList<>();
		menu.addAll(generateFoods());
		menu.addAll(generateBeverages());
		menu.addAll(generateSongs());
		return menu;
	}

	private static List<MenuItem> generateFoods(){
		List<MenuItem> menu = new ArrayList<>();
		List<String[]> foodData = seeder.seedFoodData();
		for(String[] data : foodData){
			// TO DO : konversi string dari String[] menjadi objek yang sesuai
			double price = Double.parseDouble(data[1]);
			Food makananBaru = new Food(data[0], price, data[2]);
			menu.add(makananBaru);
		}

		return menu;
	}

	private static List<MenuItem> generateBeverages(){
		List<MenuItem> menu = new ArrayList<>();
		List<String[]> beverageData = seeder.seedBeverageData();
		for(String[] data : beverageData){
			// TO DO : konversi string dari String[] menjadi objek yang sesuai
			double price = Double.parseDouble(data[1]);
			double meidoPointBonus = Double.parseDouble(data[2]);
			Beverage minumanBaru = new Beverage(data[0], price, data[3], meidoPointBonus);
			menu.add(minumanBaru);
		}

		return menu;
	}
	
	private static List<MenuItem> generateSongs(){
		List<MenuItem> menu = new ArrayList<>();
		List<String[]> songData = seeder.seedSongData();
		for(String[] data : songData){
			// TO DO : konversi string dari String[] menjadi objek yang sesuai
			double price = Double.parseDouble(data[3]);
			Song laguBaru = new Song(data[0], price, data[1], data[2]);
			menu.add(laguBaru);
		}

		return menu;
	}
}