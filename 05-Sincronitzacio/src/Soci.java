import java.util.Random;

public class Soci implements Runnable {

    Compte compteSoci = Compte.getCompte();
    
    float aportacio = 10f;

    double esperaMax=100;

    double maxAnys= 10;



    public Soci(Compte compte, float aportacio, double maxAnys){
        this.compteSoci = compte;
        this.aportacio = aportacio;
        this.maxAnys = maxAnys;
    }


    
    @Override 
    public void run() {
        Random rand = new Random(42);
        for (int i = 0; i<maxAnys * 12; i++){
            synchronized (compteSoci) {
                float saldo = compteSoci.getSaldo();
                
                if (i % 2 == 0 ){
                    saldo += aportacio;
                }else{
                    saldo -= aportacio;
                }

                compteSoci.setSaldo(saldo);
            }

            try {
                Thread.sleep(rand.nextInt((int) esperaMax + 1));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
