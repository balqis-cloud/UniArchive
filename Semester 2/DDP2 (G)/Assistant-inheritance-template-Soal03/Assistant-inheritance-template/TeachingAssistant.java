

class TeachingAssistant extends Assistant{
	private String[] course=new String[5];
	private int[] credit=new int[5];
	private int numberOfCourse;
	private double baseSalary = 200000;
	private int batasCourses = 5;
	
	public TeachingAssistant(String name, int year){
		super(name, year);
	}
	
	public String[] getCourse(){
	    return course;
	}
	
	public int[] getCredit(){
	    return credit;
	}
	
	public int getNumberOfCourse(){
	    return numberOfCourse;
	}
	
	public boolean addCourse(String courseName, int creditValue){
		// Perbaiki method ini agar sesuai permintaan soal
			course[numberOfCourse]=courseName;
			credit[numberOfCourse]=creditValue;
			numberOfCourse++;
	
	}
	
	
	//implementasikan method abstrak getSalary() yang ada pada superclass Assistant 
	@Override 
	public double getSalary(){
	
	}

	
	//tambahkan sebuah method baru agar program dapat mencetak output sesuai dengan yang diharapkan. 
	@Override
	public String toString(){
		return "" // Implementasikan
	}
	
	
	
	
}