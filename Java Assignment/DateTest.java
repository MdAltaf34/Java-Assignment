class Date {
    int day, month, year;

    Date(int d, int m, int y) {
        setDay(d);
        setMonth(m);
        setYear(y);
    }

    public void setDay(int d) {
        this.day = d;
    }

    public void setMonth(int m) {
        this.month = m;
    }

    public void setYear(int y) {
        this.year = y;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public void displayDate() {
        System.out.println("Date is: " +getDay() + "/" + getMonth() + "/" + getYear());
    }
}

public class DateTest {
    public static void main(String[] args) {
        Date d= new Date(4, 1, 2023);
        d.displayDate();
    }
}