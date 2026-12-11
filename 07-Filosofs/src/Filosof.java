public class Filosof implements Runnable{

    Forquilla forquillaDreta;

    Forquilla forquillaEsquerra;

    int gana;

    String nom;

    public Filosof(String nom, Forquilla forquillaDreta, Forquilla forquillaEsquerra){
        this.nom = nom;
        this.forquillaDreta = forquillaDreta;
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public void menjar(){
      
        if (forquillaEsquerra.enUs ==true ){
            System.out.println("Filosof agafa la forquilla esquerra");
        }
        if (forquillaDreta.enUs ==true){
            System.out.println("Filosof agafa la forquilla dreta");
        }

    }

    public void pensar(){
        
    }

@Override 
public void run(){

}
    
}
