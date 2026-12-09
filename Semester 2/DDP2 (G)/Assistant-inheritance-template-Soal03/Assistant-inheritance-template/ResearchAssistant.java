class ResearchAssistant extends TeachingAssistant{
	private String[] project=new String[3];
	private String[] category=new String[3];
	private int numberOfProject;
	private double baseSalary = 500000;
	
	public ResearchAssistant(String name, int year){
		super(name, year);
	}

	public String[] getProject(){
	    return project;
	}
	
	public String[] getCategory(){
	    return category;
	}
	
	public int getNumberOfProject(){
	    return numberOfProject;
	}
	
	public void addProject(String projectName, String projectCategory){
		project[numberOfProject]=projectName;
		category[numberOfProject]=projectCategory;
		numberOfProject++;
	}
	
	
	// perbaiki method ini 
	public double getSalary(){
		double salary = 0; 
		
		for(String cat : category){
			if(cat != null){
				if (cat.equals("lokal"))
					salary += baseSalary;
				if (cat.equals("nasional"))
					salary += baseSalary*2;
				if (cat.equals("international"))
					salary += baseSalary*3;
			}
		}

		return salary;
		
	}
	
	
	//tambahkan sebuah method baru agar program dapat mencetak output sesuai dengan yang diharapkan. 
	@Override
	public String toString(){
		return "  "; //implementasikan
	}
	
	
	
}