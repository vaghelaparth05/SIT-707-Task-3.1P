package sit707_tasks;

public class Main {

    public static void main(String[] args) {

        System.out.println("Boundary value examples for DateUtil");
        System.out.println("-----------------------------------");

        DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("Before increment: " + date);
        date.increment();
        System.out.println("After increment:  " + date);

        date = new DateUtil(1, 1, 2024);
        System.out.println("Before decrement: " + date);
        date.decrement();
        System.out.println("After decrement:  " + date);

        date = new DateUtil(28, 2, 2024);
        System.out.println("Before increment: " + date);
        date.increment();
        System.out.println("After increment:  " + date);

        date = new DateUtil(28, 2, 2023);
        System.out.println("Before increment: " + date);
        date.increment();
        System.out.println("After increment:  " + date);

        date = new DateUtil(30, 6, 2024);
        System.out.println("Before increment: " + date);
        date.increment();
        System.out.println("After increment:  " + date);

        date = new DateUtil(31, 12, 2023);
        System.out.println("Before increment: " + date);
        date.increment();
        System.out.println("After increment:  " + date);
    }
}