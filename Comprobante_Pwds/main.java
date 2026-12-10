import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Credencial pruebaCntrsn = new Contrasena("Contrasena1");
        Credencial pruebaPin = new Pin("2026");
        Credencial cdgTemp = new CodigoTemporal("cas1ta");
        
        Scanner usr = new Scanner(System.in);

        Credencial[] arrayCdncls = new Credencial[3];

        arrayCdncls[0] = pruebaCntrsn;
        arrayCdncls[1] = pruebaPin;
        arrayCdncls[2] = cdgTemp;
    
        String strVld = "";
        boolean valida = false;

        System.out.print("Introduzca una contraseña para validarla como tres posibles opciones: ");
        String contrsnaUser = usr.next();

        for (Credencial credencial : arrayCdncls) {
            valida = credencial.validar(contrsnaUser);
            strVld = "Credencial invalida";

            if (valida) {
                strVld = "Credencial valida";
            }

            System.out.println("Es la " + credencial.getClass().getSimpleName() + " valida? " + strVld);
            if(!valida) {
                credencial.mostrarError(contrsnaUser);
            }

            System.out.println();
        }

        usr.close();
    }
}
