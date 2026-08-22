import java.util.Scanner;

public class Pratice {
    private String name ;

    public String getName() {
        return name;

    }

    public void setName(String name) {
        this.name = name;

    }

    public static void main(String[] args) {
        Pratice pratice = new Pratice();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        pratice.setName(scanner.nextLine());
        System.out.println();
        System.out.println("you entered "+pratice.getName());


    }
}