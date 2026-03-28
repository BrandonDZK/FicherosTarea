import java.io.*;


public class Archivo2T {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("Restaurants.csv"));
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                String codigoPostal = datos[2];
                if (codigoPostal.startsWith("6")) {
                    System.out.println(linea);
                }
            }br.close();
        } catch (IOException e) {System.out.println("Error leyendo archivo");
        }
    }
}
