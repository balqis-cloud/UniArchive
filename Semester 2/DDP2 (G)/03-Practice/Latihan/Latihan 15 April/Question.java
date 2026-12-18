class Assistant {
    private String name;
    private int year;

    public Assistant() {
    }

    public Assistant(String name, int year) {
        this.name = name;
        this.year = year;
    }

    public String generalInfo() {
        return "Asisten nama: " + name + ", angkatan: " + year;
    }
}

class TeachingAssistant extends Assistant {
    private String[] course = new String[10];
    private int[] credit = new int[10];
    private int numberOfCourse;

    public TeachingAssistant(String name, int year, String[] course, int[] credit) {
        super(name, year);
        addCourse(course, credit);
    }

    public TeachingAssistant(String name, int year) {
        super(name, year);
    }

    // Method ini menambahkan sekumpulan course dan nilai creditnya ke array course dan array credit
    public void addCourse(String[] course, int[] credit) {
        for (int i = 0; i<course.length; i++) {
            if (numberOfCourse < this.course.length) {
                addCourse(course[i], credit[i]);
            } else{
                break;
            }
        }
    }
    
    // Method ini menambahkan sebuah course dan nilai creditnya ke array course dan array credit
    public void addCourse(String courseName, int creditValue) {
        if (numberOfCourse < this.course.length) {
            if (!isExists(courseName)) {
                course[numberOfCourse] = courseName;
                credit[numberOfCourse] = creditValue;
                // TODO:
                
            }
        }
    }

    // Method ini mengecek apakah suatu nama course sudah terdapat pada array course
    public boolean isExists(String courseName) {
        for (int i = 0; i < numberOfCourse; i++) {
            // TODO 
            if (course[i].equals(courseName)) { 
                return true;
            }
        }
        return false;
    }

    // Method ini mengembalikan gaji dari seorang teaching assistant
    public int getSalary() {
        int salary = getTotalCredit() * 100000;
        return salary;
    }

    // Method ini mengembalikan total credit mata kuliah yang diajar oleh TA
    public int getTotalCredit() {
        int totalCredit = 0;
        for (int i = 0; i < credit.length; i++) {
            totalCredit += credit[i];
        }
        return totalCredit;
    }

    // TODO: TAMBAHIN METHOD UNTUK CETAK OUTPUT
    public String printOut() {
        
    }
}

class ResearchAssistant extends Assistant {
    private String projectName;
    int levelProject;

    public ResearchAssistant(String name, int year, String project, int level) {
        super(name, year);
        projectName = project;
        levelProject = level;
    }

    // Method ini mengembalikan gajo dari seorang RA
    public int getSalary() {
        return (levelProject < 5 ? 3000000: 6000000)
    }
}

public class Question {
    public static void main(String[] args) {
        TeachingAssistant a = new TeachingAssistant("Ani", 2020, new String[]{"DDP1", "MD1"}, new int[]{4,4});
        
        TeachingAssistant b = new TeachingAssistant("Bela", 2020);
        b.addCourse("DDP2", 4);
        b.addCourse("MD2", 4);

        System.out.println(a);
        System.out.println(b);

        ResearchAssistant c = new ResearchAssistant("Cici", 2020, "information retrieval", 3);

        printSalary(a);
        printSalary(b);
        printSalary(c);
    }

    // Method ini akan mencetak informasi asisten dan gajinya
    public static void printSalary(Assistant x) {

    }
}