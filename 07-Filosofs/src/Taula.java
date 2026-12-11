public class Taula {

    Filosof comensals[] = new Filosof[5];

    Forquilla forquilles[] = new Forquilla[5];

    public Taula(){
        for (int j = 0; j < forquilles.length; j++) {
            forquilles[j] = new Forquilla(j, false);
        }

        for (int i = 0; i < comensals.length; i++) {
            comensals[i] = new Filosof(
                "Filosof " + (i + 1),
                forquilles[i],
                forquilles[(i + 1) % forquilles.length]
            );
        }
    }   

public void showTaula(){
    for (int i = 0; i < comensals.length; i++) {
        for (int j = 0; j <forquilles.length; j++) {
            System.out.println(comensals[i]);
            System.out.println(forquilles[j].getNumero());
        }
    }
}

public void cridarATaula(){
    

}

public void main(String[] args){

    showTaula();


}
}


