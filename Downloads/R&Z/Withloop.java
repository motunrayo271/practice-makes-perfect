import java.util.Arrays;

public class WithLoop{
    public static void main(String[] args){


    int[] numbers = new int[10];

    for(int index = 0; index < numbers.length; index++){

    numbers[index] = index;

    }

    System.out.println(Arrays.toString(numbers));


    }

}
