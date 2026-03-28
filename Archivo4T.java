import java.io.*;

public class Archivo4T {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("Restaurants.csv"));
            FileWriter fw = new FileWriter("Restaurants2.csv");
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (!datos[2].startsWith("6")) {
                    fw.write(linea + "\n");
                }
            }
            br.close();
            fw.close();
            System.out.println("Copia creada.");
        } catch (IOException e) {
            System.out.println("Error");
        }
    }
}