public class MainCar{

  public static void main(String[] args){

    Car car = new Car();

      car.brand = "Buggati";
      car.model = "Tourbillion";
      car.year = 2025;
      car.speed = 200;


        System.out.println(car.brand);
        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.speed);


      car.accelerate(car.speed);  
      car.brake(car.speed);
      car.displayCarDetails();


  }



}
