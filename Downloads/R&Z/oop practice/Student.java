public class Student{

  String name;
  int age;
  String department;
  int level;

  public void displayStudentInfo() {
    System.out.println("Student Information:\n");
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Department: " + department);
    System.out.println("Level: " + level);
}

   public void study(){
     System.out.println(name + " is studying.");
      }

   public void takeExams(){
      System.out.println( name + " took the exam. ");
      }


}

