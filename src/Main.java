//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
House house = new House("Baha 25",3, 85.5);
    System.out.println("Address: "+house.getAddress());
    System.out.println("Rooms: "+house.getNumbersOfRooms());
    System.out.println("Area: "+house.getArea());
    System.out.println("Price: "+house.calculatePrice());
}
