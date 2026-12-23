import java.io.IOException;
import java.util.Random;

public class Filosof implements Runnable{

    Forquilla forquillaDreta;

    Forquilla forquillaEsquerra;

    int gana;

    int iniciGana;

    int fiGana;

    String nom;

    int numeroComensal;

    public Filosof(String nom, Forquilla forquillaEsquerra, Forquilla forquillaDreta, int gana, int numeroComensal){
        this.nom = nom;
        this.forquillaDreta = forquillaDreta;
        this.forquillaEsquerra = forquillaEsquerra;
        this.gana = gana;
        this.numeroComensal = numeroComensal;
    }

    public String getNom(){
        return nom;
    }

    public void setNom(String nom){
        this.nom = nom;
    }

    public Forquilla getForquillaDreta(){
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta){
        this.forquillaDreta= forquillaDreta;
    }

    public Forquilla getForquillaEsquerra(){
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra){
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public int getGana(){
        return gana;
    }

    public void setGana(int gana){
        this.gana = gana;
    }

    public int getNumeroComensal(){
        return numeroComensal;
    }
    public void setNumeroComensal(int numeroComensal){
        this.numeroComensal = numeroComensal;
    }

    public void menjar() throws InterruptedException{
        Random rand = new Random();
        while (true) {
            forquillaEsquerra.agafar();
            if (forquillaDreta.intentarAgafar()) {
                break;
            }
            forquillaEsquerra.deixar();
            Thread.sleep(rand.nextInt(50) + 50);
        }

        try {
            forquillaEsquerra.setenUs(true);
            forquillaEsquerra.setPropietari(getNumeroComensal());
            forquillaDreta.setenUs(true);
            forquillaDreta.setPropietari(getNumeroComensal());

            int ganacalc = calcularGana(iniciGana, fiGana);
            System.out.println("El filosof " + getNom()
                + " te forquilles esq (" + getForquillaEsquerra() + ")" + " dreta (" + getForquillaDreta());
            System.out.println("Fil " + getNom()+ " menja amb gana " + ganacalc);

            System.out.println(getNom() + " menja amb gana "+ resetGana(iniciGana, fiGana));
            Thread.sleep(rand.nextInt(500) + 200);
        } finally {
            forquillaEsquerra.setenUs(false);
            forquillaEsquerra.setPropietari(-1);
            forquillaDreta.setenUs(false);
            forquillaDreta.setPropietari(-1);
            forquillaDreta.deixar();
            forquillaEsquerra.deixar();
            resetGana(fiGana, iniciGana);
            System.out.println("El filosof " + getNom()
                + " ha acabat de menjar");
            Thread.sleep(rand.nextInt(500)+200);
        }
    }
    

    public void pensar() throws InterruptedException{
        Random random = new Random();
        if (forquillaEsquerra.enUs == false && forquillaDreta.enUs == false) {
            System.out.println("pensant");
            resetGana(fiGana, iniciGana);
            Thread.sleep(random.nextInt(500)+ 200);
        }
    }

    public int calcularGana(int iniciGana, int fiGana){
        return fiGana-iniciGana;
    }

    public int resetGana(int gana, int iniciGana){
        gana = 0;
        return iniciGana = gana;
    }

    @Override
    public String toString(){
        return getNom();
    }

@Override 
public void run(){
    Random rand = new Random();
    
    try{
        while(!Thread.currentThread().isInterrupted()){
        Thread.sleep(rand.nextInt(1000));
        this.menjar();
        this.pensar();
        }
    }catch(InterruptedException e){
        Thread.currentThread().interrupt();
        return;
    }

}
    
}
