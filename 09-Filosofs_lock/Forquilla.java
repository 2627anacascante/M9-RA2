import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;

public class Forquilla {

    int numero;

    volatile boolean enUs;

    int propietari;

    Lock bloqueig = new ReentrantLock(true);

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

    public void agafar(){
        bloqueig.lock();
    }

    public boolean intentarAgafar(){
        return bloqueig.tryLock();
    }

    public void deixar(){
        bloqueig.unlock();
    }

    @Override
    public String toString(){
        return "Forquilla " + numero;
    }
}
