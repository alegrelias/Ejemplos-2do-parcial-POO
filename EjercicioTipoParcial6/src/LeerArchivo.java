import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeerArchivo {
    public static void main(String[] args){

        try(BufferedReader bf = new BufferedReader(new FileReader(args[0]))){

        String line;

        while ((line = bf.readLine())!=null) {
        System.out.println(line);
        }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
