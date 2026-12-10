public class CodigoTemporal extends Credencial{
    public CodigoTemporal(String comun) {
        super(comun);
    }

    @Override
    public void mostrarError(String pwd){
        boolean num = false;
        boolean ltra = false;

        if (pwd.length() != 6) {
            System.out.println("La longitud debe ser de 6 dígitos");
        }

        if (pwd.length() == 6) {
            for(int i = 0; i <= pwd.length() - 1; i++){
                if (!(Character.isDigit(pwd.charAt(i)))) {
                    num = false;
                }
                if (Character.isDigit(pwd.charAt(i))) {
                    ltra = false;
                }
            }

            if (!ltra) {
                System.out.println("La contraseña debe contener al menos una letra");
            }

            if (!num) {
                System.out.println("La contraseña debe contener al menos un número");
            }
        }
    }

    @Override
    public boolean validar(String pwd) {
        boolean num = false;
        boolean ltra = false;
        boolean pwdCrrt = false;

        if (pwd.length() == 6) {
            for(int i = 0; i <= pwd.length() - 1; i++){
                if (!(Character.isDigit(pwd.charAt(i)))) {
                    ltra = true;
                }
                if (Character.isDigit(pwd.charAt(i))) {
                    num = true;
                }
            }

            if (ltra && num) {
                pwdCrrt = true;
            }
        }

        return pwdCrrt;
    }
}
