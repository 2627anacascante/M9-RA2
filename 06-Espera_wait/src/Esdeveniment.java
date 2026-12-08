import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {

    private int placesdisponibles;

    public List<Assistent> assistents = new ArrayList<>();

    public Esdeveniment(
        int placesdisponibles){
        this.placesdisponibles=placesdisponibles;
    }

    public synchronized int getPlacesDisponibles(){
        return placesdisponibles;
    }

    public synchronized boolean ferReserva(Assistent assistent)
    throws InterruptedException{
        while (placesdisponibles <= 0) {
            wait();
        }
        assistents.add(assistent);
        placesdisponibles--;
        return true;
    }

    public synchronized boolean cancelaReserva(Assistent assistent){
        assistents.remove(assistent);
        
        placesdisponibles++;
        notifyAll();
        return true;
    }

}
    

    

