package sit707_tasks;

public class DateUtil {

    private static final String[] MONTHS = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };

    public static final int MIN_YEAR = 1700;
    public static final int MAX_YEAR = 2024;

    private int day;
    private int month;
    private int year;

    public DateUtil(int day, int month, int year) {
        if (!isValidDate(day, month, year)) {
            throw new IllegalArgumentException("Invalid date: " + day + "/" + month + "/" + year);
        }

        this.day = day;
        this.month = month;
        this.year = year;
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

    public void increment() {
        if (day < monthDuration(month, year)) {
            day++;
        } else if (month < 12) {
            day = 1;
            month++;
        } else {
            if (year == MAX_YEAR) {
                throw new IllegalStateException("Date cannot be incremented beyond 31 December " + MAX_YEAR);
            }

            day = 1;
            month = 1;
            year++;
        }
    }

    public void decrement() {
        if (day > 1) {
            day--;
        } else if (month > 1) {
            month--;
            day = monthDuration(month, year);
        } else {
            if (year == MIN_YEAR) {
                throw new IllegalStateException("Date cannot be decremented before 1 January " + MIN_YEAR);
            }

            month = 12;
            year--;
            day = monthDuration(month, year);
        }
    }

    public static boolean isValidDate(int day, int month, int year) {
        if (year < MIN_YEAR || year > MAX_YEAR) {
            return false;
        }

        if (month < 1 || month > 12) {
            return false;
        }

        if (day < 1 || day > monthDuration(month, year)) {
            return false;
        }

        return true;
    }

    public static int monthDuration(int month, int year) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month: " + month);
        }

        if (month == 2) {
            if (isLeapYear(year)) {
                return 29;
            }
            return 28;
        }

        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        }

        return 31;
    }

    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }

        if (year % 100 == 0) {
            return false;
        }

        return year % 4 == 0;
    }

    public String toString() {
        return day + " " + MONTHS[month - 1] + " " + year;
    }
}