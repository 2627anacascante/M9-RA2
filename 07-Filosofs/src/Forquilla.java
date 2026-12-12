

public class Forquilla {

    int numero;

    boolean enUs;

    public Forquilla(int numero, boolean enUs){

        this.numero = numero;
        this.enUs = enUs;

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

    @Override
    public String toString(){
        return "Forquilla " + numero;
    }
}
