import java.util.Scanner;

public class Practice {
    private  static String name;
    private static int rollNo;
    private static double fee;

    static {
        name="Atif";
        rollNo=1102;
        fee=4500.55;
    }



    public static String getName() {
        return name;
    }

    public static void setName(String name) {
        Practice.name = name;
    }

    public static int getRollNo() {
        return rollNo;
    }

    public static void setRollNo(int rollNo) {
        Practice.rollNo = rollNo;
    }

    public static double getFee() {
        return fee;
    }

    public static void setFee(double fee) {
        Practice.fee = fee;
    }

    public Practice(){
        System.out.println("This is default constructor");

    }
    public Practice(String name,int rollNo){
        Practice.name=name;
        Practice.rollNo=rollNo;
    }
    public Practice(String name,int rollNo,double fee){
        Practice.name=name;
        Practice.rollNo=rollNo;
        Practice.fee=fee;
    }
//    public pratice(int rollNo,String name,double )
}
