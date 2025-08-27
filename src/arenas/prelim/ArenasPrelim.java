package arenas.prelim;

import java.util.Scanner;

public class ArenasPrelim {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

   
        System.out.print("Enter price per kilogram of rice: ");
        double pricePerKg = scanner.nextDouble();

       
        System.out.print("Enter weight purchased (kg): ");
        double weight = scanner.nextDouble();

      
        double totalCost = pricePerKg * weight;

     
        System.out.printf("Total cost: %.2f\n", totalCost);       
        scanner.close();
    }
}
