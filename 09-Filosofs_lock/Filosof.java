import java.util.Random;

public class Filosof implements Runnable{

    Forquilla forquillaDreta;

    Forquilla forquillaEsquerra;

    int gana;

    String nom;

    int numeroComensal;

    public Filosof(String nom, Forquilla forquillaDreta, Forquilla forquillaEsquerra, int gana, int numeroComensal){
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

        synchronized (Forquilla.class) {
            //synchronized de objeto compartido para evitar que dos filosofos agafen la misma forquilla al mismo tiempo
            while (forquillaEsquerra.enUs || forquillaDreta.enUs) {
                if (forquillaEsquerra.enUs) {
                    System.out.println(getNom()
                        + " intenta agafar forquilla esquerra");
                } else {
                    System.out.println(getNom()
                        + " intenta agafar forquilla dreta");
                }
                gana++;
                System.out.println("El filosof " + getNom() + " gana = " + getGana());
                Forquilla.class.wait();
                //espera a que se libere alguna forquilla
            }

            forquillaEsquerra.setenUs(true);
            System.out.println("El filosof " + getNom()
                + " agafa " + getForquillaEsquerra());
                forquillaEsquerra.setPropietari(getNumeroComensal());
            forquillaDreta.setenUs(true);
            System.out.println("El filosof " + getNom()
                + " agafa " + getForquillaDreta());
                forquillaDreta.setPropietari(getNumeroComensal());
        }

        try {
            System.out.println(getNom() + " menja");
            Thread.sleep(rand.nextInt(500) + 200);
        } finally {
            synchronized (Forquilla.class) {
                forquillaEsquerra.setenUs(false);
                forquillaEsquerra.setPropietari(-1);
                forquillaDreta.setenUs(false);
                forquillaDreta.setPropietari(-1);
                Forquilla.class.notifyAll();
                //notifica a los filosofos que alguna forquilla se ha liberado
            }
            System.out.println("El filosof " + getNom()
                + " ha acabat de menjar");
        }
    }
    

    public void pensar(){
        if (forquillaEsquerra.enUs == false && forquillaDreta.enUs == false) {
            System.out.println("pensant");
        }
    }

    @Override
    public String toString(){
        return getNom();
    }

@Override 
public void run(){
    Random rand = new Random();
    
    try{
        Thread.sleep(rand.nextInt(1000));
        this.menjar();
        this.pensar();

    }catch(InterruptedException e){
        Thread.currentThread().interrupt();
        return;
    }

}
    
}
