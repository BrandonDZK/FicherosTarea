import java.io.File;
import java.util.Scanner;


public class Archivo5T {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ruta del archivo a borrar: ");
        String ruta = sc.nextLine();
        File fichero = new File(ruta);
        if (fichero.exists()) {
            if (fichero.delete()) {
                System.out.println("Archivo eliminado.");
            } else {
                System.out.println("No se pudo eliminar.");
            }
        } else {
            System.out.println("El archivo no existe.");
        }
        sc.close();
    }
}
