class Main{
	public static void main(String[] args){
		TeachingAssistant a1=new TeachingAssistant("ani", 2020);
		a1.addCourse("ddp2", 4);
		a1.addCourse("ddp1", 4);
		a1.addCourse("basdat", 4);
		a1.addCourse("banjut", 4);
		
		ResearchAssistant a2=new ResearchAssistant("budi", 2019);
		a2.addProject("projectA", "lokal");
		a2.addProject("projectB", "Nasional");

		ResearchAssistant a3=new ResearchAssistant("cici", 2019);
		a3.addProject("projectA", "International");
		a3.addProject("projectB", "National");
		
		a3.addCourse("alin", 3);
		a3.addCourse("anum", 3);

		displayAssistant(a1);
		displayAssistant(a2);
		displayAssistant(a3);

		a1.addCourse("alin", 3);
		a1.addCourse("anum", 3);
	}
	
	public static void displayAssistant(Assistant a){
		System.out.println(a);
		String salaryRupiah = Assistant.getHargaInRupiah(a.getSalary());
		System.out.printf("salary: %s \n",salaryRupiah);
	}
}