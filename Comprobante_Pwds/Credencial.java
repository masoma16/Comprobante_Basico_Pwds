public class Credencial {
    String comun;
    
    public Credencial(String comun){
        this.comun = comun;
    }

    public String getComun() {
        return this.comun;
    }

    public void setComun(String comun){
        this.comun = comun;
    }

    public void mostrarError(String comun) {
        System.out.println("Ha ocurrido un error");
    }

    public boolean validar(String contrasegna) {
        if (this.comun == contrasegna) {
            return true;
        } else {
            return false;
        }
    }
}