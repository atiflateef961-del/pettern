public class Uni {
    private String teachero;
    private String roomsAddrees;
    private int teachersoffice ;
    private int roolNo;



    public  int getRoolNo(){
        return  roolNo;
    }
    public void setRoolNo(int roolNo){
        if (roolNo>0)
            this.roolNo = roolNo;
        else
            System.out.println("invalid rollNo plz set ut again");
    }

    public static void main(String[] args) {
        Uni uni1 = new Uni();
//        uni1.t
    }
}
