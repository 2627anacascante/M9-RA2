public class Organitzador {

    static Esdeveniment esdeveniment = new Esdeveniment(5);

    static int assistents = 10;

    static Thread[] fils;

    static String nom;

    public Organitzador(){
        this.fils = new Thread[assistents];
    }

    private static void startiJoin() throws InterruptedException{
        for (int i = 0; i<assistents; i++){
            Assistent assistent = new Assistent(nom, esdeveniment);
            
            fils[i]= new Thread(assistent, "Assistent-" + (i + 1));
            fils[i].start();
        }
        for (int i = 0 ; i <assistents; i++){
            fils[i].join();
        }
            

        }
    

    public  static void main(String[] args){

        Organitzador organitzador = new Organitzador();
        
        try{
            Organitzador.startiJoin();
        }catch(InterruptedException ie){
            Thread.currentThread().interrupt();
            return;
        }
        
        }
    }

