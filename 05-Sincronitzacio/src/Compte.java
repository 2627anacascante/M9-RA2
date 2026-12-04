public class Compte {

    private static final Compte compteCorrent = new Compte(0f);
    private float saldo;
    
    private Compte(float saldoInicial){
        this.saldo = saldoInicial;
    }

    public static Compte getCompte(){
        return compteCorrent;
    }

    public float getSaldo(){
        return saldo;
    }

    public void setSaldo(float saldo){
        this.saldo = saldo;
    }
    
}
