public class Veicolo {
    // lista attributi
    public String marca;
    public String modello;
    public int annoProduzione;
    public boolean inMovimento;

    // lista costruttori
    public Veicolo(String marca, String modello, int annoProduzione){
        this.marca = marca;
        this.modello = modello;
        this.annoProduzione = annoProduzione;
        this.inMovimento = false;
    }

    public Veicolo(String marca, String modello){
        this.marca=marca;
        this.modello=modello;
        this.annoProduzione=2024;
        this.inMovimento=false;
    }

    //lista dei metodi
    public void print(){
        System.out.println("Marca: "+this.marca);
        System.out.println("Modello: "+ this.modello);
        System.out.println("Anno di produzione: " + this.annoProduzione);
        if(inMovimento) {
            System.out.println("Il veicolo è in movimento");
        } else {System.out.println("Il veicolo è fermo");}
    }

    public void avvia(){
        if(!inMovimento) {
            System.out.println("Sto avviando " + this.marca + " " + this.modello);
            this.inMovimento=true;
        } else {
            System.out.println("Il veicolo è già in movimento");
        }
    }

    public void ferma(){
        if(inMovimento) {
            System.out.println("Sto fermando " + this.marca + " " + this.modello);
            this.inMovimento=false;
        } else {
            System.out.println("Il veicolo è già fermo");
        }
    }

}
