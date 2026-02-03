import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
public class EscribirNumeros {
    public static void main(String[] args) {
        escribir();
        mostrar();
    }
    public static void escribir() {
        try(BufferedWriter escritor = new BufferedWriter(new FileWriter("Numeros.txt"))){
            int i=1;
            while(i<=10){
                //se usa el value of ya que solo se puede escribir String, por lo que pasamos de entero a String
                escritor.write(String.valueOf(i));
                escritor.newLine();
                i++;
            }
        }catch (Exception e){
            System.out.println("Error");
        }
    }
    public static void mostrar(){
        try(BufferedReader lector = new BufferedReader(new FileReader("Numeros.txt"))){
            String linea;
            while ((linea = lector.readLine()) != null){
                System.out.println(linea);
            }
            lector.readLine();
        }catch (Exception e){
            System.out.println("Error");
        }
    }
}