public class Main{
    public static void main(String[] args){
        Student student1 = new Student("Paul", 12345, 2);
        Student student2 = new Student("Anna", 67890, 4);

        student1.stelleDichVor();
        student2.stelleDichVor();

        student1.semesterErhoehen();
        IO.println(student1.getSemester());
    }
}