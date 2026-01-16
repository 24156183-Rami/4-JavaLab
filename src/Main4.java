import java.util.Scanner;

interface Employee {
    void getDetails();
}

interface Manager2 extends Employee {
    void getDeptDetails();
}

class Head implements Manager2 {
    int empid, deptid;
    String ename, deptname;

    public void getDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee id - ");
        empid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter employee name - ");
        ename = sc.nextLine();
    }

    public void getDeptDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter department id - ");
        deptid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter department name - ");
        deptname = sc.nextLine();
    }

    void display() {
        System.out.println("Employee id - " + empid);
        System.out.println("Employee name - " + ename);
        System.out.println("Department id - " + deptid);
        System.out.println("Department name - " + deptname);
    }
}

public class Main4 {
    public static void main(String[] args) {

        Head h = new Head();
        h.getDetails();
        h.getDeptDetails();
        h.display();
    }
}
