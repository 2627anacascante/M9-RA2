import java.util.Locale;

public class Associacio {

    private int numSocis = 1000;
    private Thread[] fils;

    private Associacio() {
        this.fils = new Thread[numSocis];
    }

    private void iniciaTempsSocis() {
        for (int i = 0 ; i<numSocis; i++ ){
            Soci soci = new Soci(Compte.getCompte(), 10f, 10);
            fils[i] = new Thread(soci);
            fils[i].start();
        }
    }
    
    private double esperaPeriodeSocis() throws InterruptedException {
        for (Thread fil : fils) {
            fil.join();
        }
        return Compte.getCompte().getSaldo();
    }

    private double mostraBalancComptes(){
        double saldo = Compte.getCompte().getSaldo();
        System.out.printf(Locale.US, "Saldo: %.2f%n", saldo);
        return saldo;
    }

    public static void main(String[] args) {
        Associacio associacio = new Associacio();
        associacio.iniciaTempsSocis();
        try {
            associacio.esperaPeriodeSocis();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        associacio.mostraBalancComptes();
    }
    
}
