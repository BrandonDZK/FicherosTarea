import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class Archivo3T {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            FileWriter fw = new FileWriter("Restaurants.csv", true);
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Direccion: ");
            String direccion = sc.nextLine();
            System.out.print("Codigo Postal: ");
            String cp = sc.nextLine();
            fw.write(nombre + "," + direccion + "," + cp + "\n");
            fw.close();
            System.out.println("Datos agregados.");
        } catch (IOException e) {
            System.out.println("Error escribiendo archivo");
        }
        sc.close();
    }
}
