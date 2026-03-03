//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

       /* Veicolo audi = new Veicolo("Audi", "A3",  2022);
        Veicolo bmw = new Veicolo("BMW", "M3");

        audi.print();
        audi.avvia();
        audi.print();
        audi.ferma();
        audi.print();
        bmw.print();*/


// Esercizi
// 1. classe libro con attributi: titolo, autore, numero di pagine,
// va creato costruttore e aggiunto un metodo stampa dettagli.
// Nella classe main creare almeno 2 oggetti libro.

Book esameDiCoscienza = new Book("Esame di Coscienza di un letterato", "Renato Serra", 102);

esameDiCoscienza.print();

Book _1984 = new Book("1984", "George Orwell", 322);

_1984.print();


//2. creare classe conto bancario con: numero conto e saldo
// creare costruttore che inizializzi numero di conto (con numero random) e inizializzi
//saldo a zero e metodi per depositare e prelevare denaro (no negativo).
// Aggiungere metodo stampa saldo. Nel main creare oggetto e testare i metodi

BankAccount conto = new BankAccount("Samuel");
conto.deposit(0.34);
conto.deposit(1);
conto.printBalance();
conto.withdrawal(0.34);
conto.printBalance();


//3. classe studente: nome, cognome, lista voti (array con dimensione fissa 5)
// Costruttore che inizializzi i campi e metodo calcola media. Metodo stampa dettagli compresi voti e media.
// Creare nel main almeno 2 studenti e testare tutti i metodi.

Student Samuel = new Student("Samuel", "Valentini");
Samuel.getDetails();
Samuel.giveGrade(10);
Samuel.getDetails();
Samuel.giveGrade(9);
Samuel.getDetails();
Samuel.giveGrade(11);
Samuel.giveGrade(10);
Samuel.giveGrade(10);
Samuel.giveGrade(10);

Samuel.getDetails();

Samuel.giveGrade(10);

Samuel.getDetails();

Student Gino = new Student ("Gino", "Paoli");
Gino.getDetails();
Gino.giveGrade(8);
Gino.giveGrade(10);
Gino.getDetails();
    }
}