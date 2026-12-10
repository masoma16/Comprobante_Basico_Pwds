public class Pin extends Credencial{
    public Pin(String comun){
        super(comun);
    }

    @Override
    public void mostrarError(String pwd){
        if (pwd.length() != 4) {
            System.out.println("La longitud debe ser de 4 dígitos");
        }

        for(int i = 0; i <= pwd.length() - 1; i++){
            if (!(Character.isDigit(pwd.charAt(i)))) {
                System.out.println("El pin debe ser unicamente numérico");
                break;
            }
        }
    }

    @Override
    public boolean validar(String pwd) {
        boolean pwdCrrt = true;

        if (pwd.length() == 4) {
            for(int i = 0; i <= pwd.length() - 1; i++){
                if (!(Character.isDigit(pwd.charAt(i)))) {
                    pwdCrrt = false;
                    break;
                }
            }
        } else {
            pwdCrrt = false;
        }

        return pwdCrrt;
    }
}
