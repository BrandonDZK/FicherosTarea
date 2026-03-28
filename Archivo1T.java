import java.io.File;
import java.util.Scanner;



public class Archivo1T {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Ingrese la ruta del archivo o carpeta: ");
        String ruta = teclado.nextLine();
        File fichero = new File(ruta);
        if (fichero.exists()) {
            System.out.println("El fichero EXISTE");
            if (fichero.isDirectory()) {
                System.out.println("Es un DIRECTORIO");
            } else {System.out.println("Es un FICHERO");
                System.out.println("Nombre: " + fichero.getName());
                System.out.println("Tamaño: " + fichero.length() + " bytes");
                System.out.println("Permiso lectura: " + fichero.canRead());
                System.out.println("Permiso escritura: " + fichero.canWrite());
            }
        } else {System.out.println("El fichero NO existe");
        }teclado.close();
    }
}