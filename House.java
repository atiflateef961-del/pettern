public class House {
    private static String name;


    public House(String name) {
        this.name = name;
    }

    private String color;
    public void setColor(String color){
        this.color = color;
    }
        public String getColor () {
           return color  ;

        }
    public void setName(String name){
            this.name = name;
        }
    public String getName(){
        return name;
    }
    public static void main(String[]args){
        House h1=new House("tiff");
        System.out.println();

    }









}




