public class Contrasena extends Credencial{
    public Contrasena(String comun){
        super(comun);
    }
    
    @Override
    public void mostrarError(String pwd){
        boolean digito = false;
        if (pwd.length() >= 10) {
            System.out.println("La contraseña debe ser de una longitud mayor a 10");
        }

        if (pwd != pwd.toLowerCase()) {
            System.out.println("La contraseña debe incluir una mayúscula");
        }

        for(int i = 0; i <= pwd.length() - 1; i++){
            if (Character.isDigit(pwd.charAt(i))) {
                digito = true;
                break;
            }
        }

        if(!digito) {
            System.out.println("La contraseña debe incluir un número");
        }
    }

    @Override
    public boolean validar(String pwd){
        boolean pwdCrrt = false;

        if ((pwd.length() >= 10) && (pwd != pwd.toLowerCase())) {
            for(int i = 0; i <= pwd.length() - 1; i++){
                if (Character.isDigit(pwd.charAt(i))) {
                    pwdCrrt = true;
                    break;
                }
            }
        }

        return pwdCrrt;
    }
}
