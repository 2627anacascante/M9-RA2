import java.util.Random;

public class Soci implements Runnable {

    Compte compteSoci = Compte.getCompte();
    
    float aportacio = 10f;

    double esperaMax=100;

    Random rand;

    double maxAnys= 10;



    public Soci(Compte compte, float aportacio, double maxAnys){
        this.compteSoci = compte;
        this.aportacio = aportacio;
        this.maxAnys = maxAnys;
    }

    public void gestioSoci(){
        for (int i = 0; i<maxAnys * 12; i++){

            float saldo = compteSoci.getSaldo();
            
            if (i % 2 == 0 ){
            saldo += aportacio;
            }else{
            saldo -= aportacio;
            }

            compteSoci.setSaldo(saldo);
        }
    }
    
    @Override 
    public void run() {
        
    }
}
