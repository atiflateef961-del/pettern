public class car {
    private String name;
    private String color;
    private String model;
    private String address;
    private int number=67;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    public String getName() {
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setRoll(int number){
        this.number=number;
    }
    public int getNumber(){
        return number;
    }
    public static void main (String[]args){
        car atif=new car();
        atif.setName("car");
        atif.setModel("24");
        atif.setAddress("bhwalpur");
        System.out.println(atif.getName());
        System.out.println(atif.getModel());
        System.out.println(atif.getAddress());
    }


}

