public class House {
    private String address;
    private int numbersOfRooms;
    private double area;

    public House(String address, int numbersOfRooms, double area) {
        this.address = address;
        this.numbersOfRooms = numbersOfRooms;
        this.area = area;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getNumbersOfRooms() {
        return numbersOfRooms;
    }

    public void setNumbersOfRooms(int numbersOfRooms) {
        this.numbersOfRooms = numbersOfRooms;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double calculatePrice(){
        return area*1000;
    }
}
