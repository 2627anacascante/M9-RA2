import java.util.Random;

public class Filosof implements Runnable{

    Forquilla forquillaDreta;

    Forquilla forquillaEsquerra;

    int gana;

    String nom;

    public Filosof(String nom, Forquilla forquillaDreta, Forquilla forquillaEsquerra, int gana){
        this.nom = nom;
        this.forquillaDreta = forquillaDreta;
        this.forquillaEsquerra = forquillaEsquerra;
        this.gana = gana;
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

    public void menjar() throws InterruptedException{
        Random rand = new Random();

        while (true) {
            synchronized (forquillaEsquerra) {
                if (forquillaEsquerra.enUs) {
                    System.out.println("El filosof " + getNom()
                        + "  espera perquè " + getForquillaEsquerra() + " està ocupada");
                    Thread.sleep(rand.nextInt(100) + 50);
                    gana++;
                    System.out.println("El filosof " + getNom() + " gana = " + getGana());

                    continue;
                }

                forquillaEsquerra.setenUs(true);
                System.out.println("El filosof " + getNom()
                    + " agafa " + getForquillaEsquerra());
            }

            synchronized (forquillaDreta) {
                if (forquillaDreta.enUs) {
                    synchronized (forquillaEsquerra) {
                        forquillaEsquerra.setenUs(false);
                    }
                    System.out.println("El filosof " + getNom()
                        + " deixa " + getForquillaEsquerra()
                        + " i espera perquè " + getForquillaDreta() + " està ocupada");
                    gana++;
                    System.out.println("El filosof " + getNom() + " gana = " + getGana());
                    Thread.sleep(rand.nextInt(100) + 50);
                    continue;
                }

                forquillaDreta.setenUs(true);
                System.out.println("El filosof " + getNom()
                    + " agafa " + getForquillaDreta());
            }

            System.out.println("El filosof " + getNom() + " menja");
            Thread.sleep(rand.nextInt(500) + 200);

            synchronized (forquillaEsquerra) {
                forquillaEsquerra.setenUs(false);
            }
            synchronized (forquillaDreta) {
                forquillaDreta.setenUs(false);
            }

            System.out.println("El filosof " + getNom()
                + " ha acabat de menjar");
            return;
        }
    }
    

    public void pensar(){
        if (forquillaEsquerra.enUs == false && forquillaDreta.enUs == false) {
            System.out.println("El filosof " + getNom() + " pensa");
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
