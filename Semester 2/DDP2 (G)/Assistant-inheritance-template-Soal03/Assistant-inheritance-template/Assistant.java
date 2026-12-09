import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

public abstract class Assistant{
	private String name;
	private int year;
	
	public Assistant(String name, int year){
		this.name=name;
		this.year=year;
	}
	
	public String getName(){
		return name;
	}

	public int getYear(){
		return year;
	}
	
	public abstract double getSalary();
	
	@Override
	public String toString(){
		return "asisten nama: "+name+", angkatan: "+year;
	}
	
	public static String getHargaInRupiah(double harga){
       NumberFormat numberFormat = NumberFormat.getCurrencyInstance(Locale.of("in", "ID"));
       DecimalFormatSymbols decimalFormatSymbols = ((DecimalFormat) numberFormat).getDecimalFormatSymbols();
       decimalFormatSymbols.setCurrencySymbol("Rp. ");
       ((DecimalFormat) numberFormat).setDecimalFormatSymbols(decimalFormatSymbols);
       return numberFormat.format(harga).trim();       
   }


}





