public class Main{

  public static void main(String[] args){

    Student students = new Student();

    students.name = "odili";
    students.age = 17;
    students.department = "Software Engineering";
    students.level = 4;

      System.out.println(students.name);
      System.out.println(students.age);
      System.out.println(students.department);
      System.out.println(students.level);

    students.displayStudentInfo();
    students.study();
    students.takeExams();
  }
}
