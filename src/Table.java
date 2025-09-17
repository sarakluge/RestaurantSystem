public class Table {
    private int number;
    private boolean isBooked;
    private String bookedBy;

    public Table(int number) {
        this.number = number;
        this.isBooked = false;
        this.bookedBy = null;
    }

    public int getNumber() {
        return number;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public String getBookedBy() {
        return bookedBy;
    }

    public void bookTable(String guestName) {
        if (!isBooked) {
            isBooked = true;
            bookedBy = guestName;
            System.out.println("Table " + number + "is booked by " + guestName);
        } else {
            System.out.println("Table " + number + " is already booked.");
        }
    }

    public void freeTable() {
        if (isBooked) {
            System.out.println("Table " + number + "is free from booking (" + bookedBy + ")");
            isBooked = false;
            bookedBy = null;
        } else {
            System.out.println("Table " + number + " is already free.");
        }
    }
}
