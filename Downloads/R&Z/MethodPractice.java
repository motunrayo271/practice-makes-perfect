public class MethodPractice{
    public static void main(String[] args){

        int total = sumOfNumbers(24 , 12);
        double average = averageOfNumbers(total, 2);
        

        System.out.println(average);

    }

     
 

    public static int sumOfNumbers(int num1, int num2){

        int sum = num1 + num2;
        
        return sum;
        
    }


    public static double averageOfNumbers(int sum, int length){

        double average = sum/length;

        return average;
    }






}
    
