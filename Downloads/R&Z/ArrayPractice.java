  import java.util.Scanner;
      public class ArrayPractice {

        public static void main(String[] args){
           Scanner input = new Scanner(System.in);

          
           int[] array = new int[5];


            for(int index = 0; index < array.length; index ++){

                System.out.print("Enter Number " + (index + 1) + ": ");
                    int number = input.nextInt();

                 array[index] = number;
               
            }


        for(int index = 0; index < array.length; index ++){
    
            System.out.println(array[index]);


}
                   



    }

}
