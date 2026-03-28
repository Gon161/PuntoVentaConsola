import javax.swing.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        boolean menu = true;
        do {
            System.out.println("Hola bienvenido al punto de venta Gnova");
            System.out.println("Para poder utilizar el sistema por favor inicia sesion o registrate");
            System.out.println("1. Para iniciar sesion");
            System.out.println("2. Registro");
            System.out.println("3. Salir");
            try{

             int opcion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese opcion:"));
             JOptionPane.showMessageDialog(null,"Hola");
                System.out.println(opcion);
            }catch (Exception ex){

            }



        }while(menu);

    }
}