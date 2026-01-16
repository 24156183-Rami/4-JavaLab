import java.util.Scanner;

interface Salary {
    void earnings();
    void deductions();
    void bonus();
}

class Manager implements Salary {
    int basic = 50000;

    public void earnings() {
        int earn = basic + (basic * 80 / 100) + (basic * 15 / 100);
        System.out.println("Earnings - " + earn);
    }

    public void deductions() {
        int ded = basic * 12 / 100;
        System.out.println("Deduction - " + ded);
    }

    public void bonus() {
        int bon = basic * 50 / 100;
        System.out.println("Bonus - " + bon);
    }
}

class Substaff extends Manager {
    public void bonus() {
        int bon = basic * 50 / 100;
        System.out.println("Bonus - " + bon);
    }
}

public class Main3 {
    public static void main(String[] args) {

        Substaff s = new Substaff();
        s.earnings();
        s.deductions();
        s.bonus();
    }
}
