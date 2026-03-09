class Room {
    String size;
    int numOfBeds;

    Room(String s, int b) {
        size = s;
        numOfBeds = b;
    }

    void display() {
        System.out.println("Room Details: ");
        System.out.println("Room size: " + size);
        System.out.println("Number of Beds: " + numOfBeds);
    }
}
public class RoomTypes {
    public static void main(String[] args) {
        Room standard = new Room("Standard", 10);
        Room deluxe = new Room("Deluxe", 5);
        Room suite = new Room("Suite", 2);

        standard.display();
        deluxe.display();
        suite.display();
    }
}
