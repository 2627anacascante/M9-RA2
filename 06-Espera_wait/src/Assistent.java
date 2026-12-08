import java.util.Random;

public class Assistent implements Runnable{

    Esdeveniment esdeveniment;
    String nom;

    public Assistent(
        String nom,
        Esdeveniment esdeveniment)
        {
            this.nom = nom;

            this.esdeveniment = esdeveniment;
        }
  


    @Override 
    public void run() {
        Random rand = new Random();

        if (rand.nextBoolean()) {
            try {
                if (esdeveniment.ferReserva(this)) {
                    System.out.println(Thread.currentThread().getName() + " ha fet la reserva. Places disponibles: " + esdeveniment.getPlacesDisponibles());
                } else {
                    System.out.println(Thread.currentThread().getName() + " no ha pogut reservar: no queden places.");
                }
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                return;
            }
        } else if (rand.nextBoolean()) {
            if (esdeveniment.cancelaReserva(this)){
                System.out.println(Thread.currentThread().getName()+ " ha cancelat una reserva. Places disponibles: "+ esdeveniment.getPlacesDisponibles());
                }else{
                System.out.println(Thread.currentThread().getName() + " no ha pogut reservar una reserva inexistent. Places disponibles: " + esdeveniment.getPlacesDisponibles());

            }
        }
        
        try {
            Thread.sleep(rand.nextInt(1));
        }catch(InterruptedException ie) {
            Thread.currentThread().interrupt();
            return;
        }
    }
}