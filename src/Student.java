import java.lang.reflect.Array;
import java.util.Arrays;

public class Student {
    public String name;
    public String surname;
    public double[] grades;

    public Student (String _name, String _surname) {
        this.name = _name;
        this.surname=_surname;
        this.grades = new double[5];
    }

    public void getAverage(){
        double average;
        double counter = 0;
        double total=0;
        for (int i = 0 ; i<grades.length ; i++) {
            if (grades[i]!=0){
                total += grades[i];
                counter +=1;
            } else {break;}
        }
        if (counter!=0) {average=total/counter;
            System.out.println("La media dei voti è: "+average);
        }
    }

    public void getDetails () {
        System.out.println();
        System.out.println(this.name);
        System.out.println(this.surname);
        if (grades[0]!=0){
        System.out.println(Arrays.toString(grades));}
        this.getAverage();
        System.out.println();
    }

    public void giveGrade(double value) {
        if (0<value && value<=10) {
for (int i = 0 ; i<grades.length ; i++) {
    if (i==grades.length-1 && grades[i]!=0) {
        System.out.println("Sono già stati assegnati 5 voti, impossibile assegnarne un sesto.");
    }

    if (grades[i]==0) {
        grades[i]=value;
        break;
    }

}
        }
        else System.out.println("Voto in formato errato, riprovare.");
    }

}
