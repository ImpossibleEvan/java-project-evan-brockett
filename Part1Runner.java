import java.io.FileNotFoundException;
import java.util.Arrays;

public class Part1Runner {

    public static void main(String[] args) throws FileNotFoundException {
        NumberProcessor np = new NumberProcessor();
        np.readNumbers("number.txt");

        System.out.println(np);
        System.out.println("Sorted: " + Arrays.toString(np.getSortedNumbers()));
        System.out.println("Product: " + np.getProduct());
        System.out.println("Max: " + np.getMaximum());
        System.out.println("Min: " + np.getMinimum());
    }
}