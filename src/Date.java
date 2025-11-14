import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.DateTimeFormatterBuilder;
import java.time.LocalDate;

public class Date {
    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public String toString(){
        return String.format("%02d/%02d/%04d\n", day, month, year);
    }

    public LocalDate toLocalDate(){
        return LocalDate.of(year, month, day);
    }

    public String getDay() {
        return String.format("%02d", day);
    }
    public String getMonth() {
        return String.format("%02d", month);
    }
    public String getYear() {
        return String.format("%04d", year);
    }

    public int getUnformattedDay() {
        return day;
    }
    public int getUnformattedMonth() {
        return month;
    }
    public int getUnformattedYear() {
        return year;
    }

    public boolean isLeapYear(int year) {
        if (year % 4 != 0) {
            return false;
        }
        else if (year % 400 == 0) {
            return true;
        }
        else if (year % 100 == 0) {
            return false;
        }
        else {
            return true;
        }
    }
}
