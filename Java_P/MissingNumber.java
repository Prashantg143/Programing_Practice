import java.util.ArrayList;

public class MissingNumber {

    // Main method to test the findmissing function
    public static void main(String[] args){
        int[] arr = {3, 5, 6};
        // Call the findmissing function to find missing numbers in the array
        findmissing(arr);
    }

// Function to find missing numbers in the given array
    public static void findmissing(int [] arr){

        // Check for null or empty input
        if (arr == null || arr.length == 0) {
            System.out.println("No missing numbers");
            return;
        }
        // Get the first element of the array
        int a = arr[0];
        // Get the last element of the array
        int b = arr[arr.length - 1];


        // Create an ArrayList to store the missing numbers
        ArrayList<Integer> list = new ArrayList<>();
        // Iterate through the range from the first to the last element of the array
        for (int i = a; i <= b; i++) {
            // Check if the current number is not present in the array
            if (!contains(arr, i)) {
                // If the number is missing, add it to the list
            list.add(i);
            }
        }
        // Print the missing numbers if any, otherwise indicate that there are no missing numbers
        if (list.size() > 0) {
            System.out.println("Missing numbers are: " + list);
        } else {
            System.out.println("No missing numbers");
        }
    }
        // Helper function to check if a number is present in the array
    public static boolean contains(int[] arr, int num) {
        // Iterate through the array to check for the presence of the number
        for (int i = 0; i < arr.length; i++) {
            // If the number is found, return true
            if (arr[i] == num) {
                return true;
            }
        }
        return false;
    }

}
