import java.util.Scanner;

public class  Main{


    public static void main(String[] args) {
//        Practice p3=new Practice();
//        Practice p1=new Practice("Atif",1102);
//        Practice p2=new Practice("Vinod",2220,4500.00);
        System.out.println(Practice.getName());
        System.out.println(Practice.getRollNo());
        System.out.println(Practice.getFee());

        City city1 = new City();

        city1.setName("gfhsd");
        city1.setArea(23.90);
        System.out.println("city1 is : "+city1);
        City city2 = new City(city1);
        System.out.println("city2 is  copy of City 1 : "+ city2);

        City city3 = new City(23.4 ,"BWP");
        System.out.println("city3 is : "+city3);



    }

}


