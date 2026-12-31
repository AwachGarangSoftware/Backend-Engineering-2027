package Day_01;

public class Calculate {
     
    public static double calculateAverage(int arr[]) {
        int sum = 0;
        
            if ( arr == null || arr.length == 0) {
                   throw new IllegalArgumentException(
                       "Array cannot be empty or null" );

            }
        

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double average = (double) sum / arr.length;
        return average;
    }

    public static void main(String[] args) {
        int[] numbers = {80, 70, 90, 60};
        double average = calculateAverage(numbers);
        System.out.println("The average is: " + average);
      
        try{
        numbers = new int[]{};
        average = calculateAverage(numbers);
        System.out.println("The average is: " + average);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
