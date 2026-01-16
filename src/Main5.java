import java.util.Scanner;

class SubstringConcat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        System.out.print("Enter first substring: ");
        String sub1 = sc.nextLine();

        System.out.print("Enter second substring: ");
        String sub2 = sc.nextLine();

        if (str1.contains(sub1) && str2.contains(sub2)) {
            String result = sub1 + sub2;
            System.out.println("Concatenated substring: " + result);
        } else {
            System.out.println("One or both substrings not present");
        }
    }
}
