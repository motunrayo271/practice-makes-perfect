public class Car{

  String brand;
  String model;
  int year;
  int speed;

  public void accelerate(int speed){
   int acceleration = speed + 20;
  System.out.println("car is accelerating by " + acceleration  + " meters.");
  }


  public void brake(int speed){
    int stop = speed - 10;
    System.out.println("car is on hold by " + stop + " meters \n");
  }


  public void displayCarDetails(){
    System.out.println("Car Details:  \n");
    System.out.println("Brand: " + brand);
    System.out.println("Model: " + model);
    System.out.println("Year: " + year);
    System.out.println("Speed: " + speed);

  }


}
