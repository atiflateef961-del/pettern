public class City {
    private String name;
    private String province;
    private double area;
    static String planet;

    City(){
        planet="earth";
    }
    City(String name){
        this.name = name; 
    }
    City(String name , double area){
        this.name = name;
        this.area = area;
    }
    City(double area , String name){
        this.area = area;
        this.name = name;
    }
    City(City city){
        name = city.name;
        province = city.province;
        area = city.area;

    }

    @Override
    public String toString() {
        return "City{" +
                "name='" + name + '\'' +
                ", province='" + province + '\'' +
                ", area=" + area +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public static String getPlanet() {
        return planet;
    }

    public static void setPlanet(String planet) {
        City.planet = planet;
    }


}

