import java.util.Scanner;

public class LeibnizPiCalculation {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println("N \t\t Pi");
        System.out.println("------------------------");
        for(int i = 0; i <= n; i += 100){
            System.out.println(i+"\t\t"+getLeibniz(i));
        }
        input.close();
    }

    // --- HELPER METHODS BELOW ---

    // TODO 3: Create the getNumerator() method
    // It takes an int 'k' as a parameter and returns a double.
    // Formula: (-1)^k * 4
    // ADVERSARIAL HINT: Use Math.pow() for the exponent!
    public static double getNumerator(int k) {
        return Math.pow(-1, k) * 4.0;
    }
    
    // TODO 4: Create the getDenominator() method
    // It takes an int 'k' as a parameter and returns a double (or int).
    // Formula: (2 * k) + 1
    public static double getDenominator(int k) {
        return (2.0 * k) + 1.0;
    }
    
    // TODO 5: Create the getLeibniz() method
    // It takes an int 'n' as a parameter and returns a double.
    // Create a 'pi' tracking variable set to 0.0.
    // Loop from 0 up to 'n' (inclusive). 
    // In the loop: Add (getNumerator(i) / getDenominator(i)) to your 'pi' variable.
    // Finally, return the calculated pi.
    public static double getLeibniz(int n) {
        double pi = 0.0;
        for (int k = 0; k <= n; k++) {
            pi += getNumerator(k) / getDenominator(k);
        }
        return pi;
    }
}
