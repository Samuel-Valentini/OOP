import java.math.BigDecimal;
import java.util.Locale;
import java.util.Random;

public class BankAccount {

    public String accountId;
    public BigDecimal balance;
    public String owner;

    public BankAccount (String _owner) {
        this.accountId="CC";
        for (int i = 0; i<15; i++) {
            int num = new Random().nextInt(10);
            this.accountId += num;
        }

        this.balance = BigDecimal.valueOf(0.00);
        this.owner=_owner;
    }

    public void printBalance() {
        System.out.println();
        System.out.println("Proprietario: " + this.owner);
        System.out.println("Numero del conto: " + this.accountId);
        System.out.println("Saldo: "+String.format(Locale.ITALY, "%,.2f", this.balance)+" €");
        System.out.println();
    }

    public void deposit(double value) {
    this.balance = this.balance.add(BigDecimal.valueOf(value));
        System.out.println("Deposito effettuato, nuovo saldo: "+String.format(Locale.ITALY, "%,.2f", this.balance)+" €");
    }

    public void withdrawal(double value) {
        if (BigDecimal.valueOf(value).compareTo(this.balance) <=0) {
            this.balance = this.balance.subtract(BigDecimal.valueOf(value));
            System.out.println("Prelievo effettuato, nuovo saldo: "+String.format(Locale.ITALY, "%,.2f", this.balance)+" €");
        } else {
            System.out.println("Saldo insufficiente, prelievo negato. Saldo attuale: " +String.format(Locale.ITALY, "%,.2f", this.balance)+" €");
        }

    }



}
