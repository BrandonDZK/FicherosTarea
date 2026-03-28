import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.*;
public class Ficherosenjava2{
    public static void main(String [] arg) {
        File archivo = null;
        FileReader reader = null;
        BufferedReader buffer = null;
        try {
            archivo = new File("C:\\directorioArchivo\\archivo.txt");
            reader = new FileReader (archivo);
            buffer = new BufferedReader(reader);
            String linea;
            while( (linea=buffer.readLine()) != null) {
                System.out.println(linea);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }finally{
            try{
            }catch (Exception e2){
                e2.printStackTrace();
            }
        }
    }


}


