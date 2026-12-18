

public class Forquilla {

    int numero;

    boolean enUs;

    int propietari;

    final int lliure = -1;

    public Forquilla(int numero, boolean enUs, int propietari) {

        this.numero = numero;
        this.enUs = enUs;
        this.propietari = propietari;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero){
        this.numero = numero;
    }

    public boolean getenUs(){
        return enUs;
    }

    public void setenUs(boolean enUs){
        this.enUs = enUs;
    }

    public int getPropietari() {
        return propietari;
    }
    public void setPropietari(int propietari) {
        this.propietari = propietari;
    }

    @Override
    public String toString(){
        return "Forquilla " + numero;
    }
}
