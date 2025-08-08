class Room {
    int roomNo;
    String roomType;
    double roomArea;
    boolean acMachine;
    Room(int no, String t, double area, boolean ac){
        setData(no, t, area, ac);
    }
    public void setData(int no, String t, double area, boolean ac) {
        this.roomNo = no;
        this.roomType = t;
        this.roomArea = area;
        this.acMachine = ac;
    }

    public void displayData() {
        System.out.println("The room number is: " + roomNo+ "\nThe room Type is: " + roomType+ "\nThe room area is: "+ roomArea);
        String s = (acMachine) ? "present" : "not present";
        System.out.println("The A / c Machine is "+s);
    }
}

public class Assignment30 {
    public static void main(String[] args) {
        Room room = new Room(101, "Single", 240.0, true);
        room.displayData();
    }
}