// this is a sample class with the name Student 

public class Student{
    // Attribute
    private String name;
    private int matrikelnummer;
    private int semester;

    // Konstruktor
    public Student(String name, int matrikelnummer, int semester){
        this.name = name;
        this.matrikelnummer = matrikelnummer;
        this.semester = semester;
    }

    // Methode for presentation
    public void stelleDichVor(){
        IO.println("Hallo, ich bin " + this.name);
        IO.println("Meine Matrikelnummer ist: " + this.matrikelnummer);
    }

    public void semesterErhoehen(){
        this.semester++;
    }

    public int getSemester() {
        return this.semester;
    }

}
