public class Associacio {

    double numSocis = 1000;

    double socis[] ;

    private Associacio( double numSocis, double socis[]){
        this.numSocis = numSocis;
        this.socis = socis;
    }

    private void iniciaTempsSocis() {

        for (int i = 0 ; i<numSocis; i++ ){
            Soci soci = new Soci(Compte.getCompte(), 10f, 10);
            Thread thread = new Thread(soci);
            thread.start();
        }

    }
    
    private double esperaPeriodeSocis(){

        for (Thread soc: soci){
            soc.join();
        }

    }

    private double mostraBalancComptes(){

    }

    public static void main(String[] args) {
        iniciaTempsSocis();
        esperaPeriodeSocis();
        mostraBalancComptes();
    }
    
}
