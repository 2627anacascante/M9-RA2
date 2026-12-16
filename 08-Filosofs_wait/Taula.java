public class Taula {

    Filosof comensals[] = new Filosof[5];

    Forquilla forquilles[] = new Forquilla[5];

    Thread filsFilofs[] = new Thread[5];

    public Taula(){
        for (int j = 0; j < forquilles.length; j++) {
            forquilles[j] = new Forquilla(j, false,j);
        }

        for (int i = 0; i < comensals.length; i++) {
            comensals[i] = new Filosof(
                "Filosof " + (i + 1),
                forquilles[i],
                forquilles[(i + 1) % forquilles.length], 0, i);
        }
    }   

public void showTaula(){
    System.out.println("+------------+-------------+-------------+");
    System.out.printf("| %-10s | %-11s | %-11s |%n", "Filosof", "Esquerra", "Dreta");
    System.out.println("+------------+-------------+-------------+");

    for (int i = 0; i < comensals.length; i++) {
        System.out.printf("| %-10s | %-11s | %-11s |%n",
            comensals[i].getNom(),
            forquilles[i],
            forquilles[(i + 1) % forquilles.length]);
    }

    System.out.println("+------------+-------------+-------------+");
}

public void cridarATaula() throws InterruptedException{
    for (int j= 0; j<forquilles.length; j++){
        forquilles[j].setenUs(false);
    }
        
        for (int i = 0; i<comensals.length; i++){
        filsFilofs[i] = new Thread(comensals[i]);
        filsFilofs[i].start();
        }
    }


public static void main(String[] args){

    Taula taula = new Taula();

    try{
    taula.showTaula();
    taula.cridarATaula();
    }catch(InterruptedException ie){
        Thread.currentThread().interrupt();
    }

}
}


