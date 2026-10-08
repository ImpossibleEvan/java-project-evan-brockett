import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class NumberProcessor {

    // Declare the required instance variables.
    // Since zero values are rejected, 0 will mean empty
    private final int[] list;
    private int back = 0;
    // The front is always 0

    public NumberProcessor() {
        // Initialize the instance variables.
        list = new int[20];
    }

    public void readNumbers(String fileName) throws FileNotFoundException {
        // Read and validate 20 integers from the file.
        File file = new File("C:\\Users\\impos\\Music\\java-project-evan-brockett\\" + fileName); // You wouldn't use this normally but the IDE is so ungodly broken that it can't find the file otherwise.
        Scanner scanner = new Scanner(file);
        while(scanner.hasNext() && back < 20) {
            if(scanner.hasNextInt()){
                int number = scanner.nextInt();
                if(number != 0 && number >= -100 && number <= 100) { // Reject values (not between -100 and 100) and 0
                    list[back] = number;
                    back++;
                }
            }
            else {
                scanner.next(); // Skip non-integer tokens
            }
        }
        scanner.close();
    }

    public int[] getNumbers() {
        // Return the numbers.
        return Arrays.copyOf(list, back);
    }

    public void setNumbers(int[] numbers) {
        // Set the numbers.
        for(int i = 0; i < numbers.length && i < 20; i++) {
            list[i] = numbers[i];
        }
    }

    public int[] getSortedNumbers() {
        // Return the numbers in ascending order.
        int[] sorted = getNumbers();
        Arrays.sort(sorted);
        return sorted;
    }

    public BigInteger getProduct() {
        BigInteger product = BigInteger.ONE;
        for(int i = 0; i < back; i++) {
            product = product.multiply(BigInteger.valueOf(list[i]));
        }
        return product;
    }

    public int getMinimum() {
        // Find the minimum using a typical linear search (faster than sorting + binary search).
        int[] numbers = getNumbers();
        if(numbers.length == 0) {
            throw new IllegalStateException("No numbers available");
        }
        int min = numbers[0];
        for(int i = 1; i < numbers.length; i++) {
            if(numbers[i] < min) {
                min = numbers[i];
            }
        }
        return min;
    }

    public int getMaximum() {
        // Find the maximum using a typical linear search (faster than sorting + binary search).
        int[] numbers = getNumbers();
        if(numbers.length == 0) {
            throw new IllegalStateException("No numbers available");
        }
        int max = numbers[0];
        for(int i = 1; i < numbers.length; i++) {
            if(numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    public void setNumber(int index, int value) {
        // Set a specific number at the given index.
        if(index < 0 || index >= back) {
            return; // Ignore invalid indices
        }
        if(value == 0 || value < -100 || value > 100) {
            return; // Ignore invalid values
        }
        list[index] = value;
    }

    public int getNumber(int index) {
        // Get a specific number at the given index.
        if(index < 0 || index >= back) {
            return 0; // Invalid, return 0, an invalid value to get
        }
        return list[index];
    }

    public void appendNumber(int value) {
        // Append a number to the list
        if(back < 20 && value != 0 && value >= -100 && value <= 100) {
            list[back] = value;
            back++;
        }
    }

    @Override 
    public String toString() {
        // Return a string representation of the numbers.
        return Arrays.toString(getNumbers());
    }
}
