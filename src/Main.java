//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int age = 1;
        boolean adult = age >= 18;
        if (adult) {
            System.out.println("Если возраст человека равен " + age + " - он совершеннолетний.");
        } else {
            System.out.println("Если возраст человека равен " + age + " - он не достиг совершеннолетия, нужно немного подождать.");
        }

        int temp = 10;
        boolean cold = temp <= 5;

        if (cold) {
            System.out.println("На улице " + temp + " градусов, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temp + " градусов, можно идти без шапки");
        }

        int speed = 10;
        boolean fine = speed > 60;
        if (fine) {
            System.out.println("Если скорость " + speed + " км/ч, то придется заплатить штраф.");
        } else {
            System.out.println("Если скорость " + speed + " км/ч, то можно ездить спокойно.");
        }

        int age2 = 24;

        if (age2 >= 2 && age2 <= 6) {
            System.out.println("Если возраст человека равен " + age2 + " то ему нужно ходить в детский сад.");
        }
        if (age2 >= 7 && age2 <= 17) {
            System.out.println("Если возраст человека равен " + age2 + " то ему нужно ходить в школу.");
        }
        if (age2 >= 18 && age2 <= 24) {
            System.out.println("Если возраст человека равен " + age2 + " то ему нужно ходить в университет.");
        }
        if (age2 > 24) {
            System.out.println("Если возраст человека равен " + age2 + " то ему нужно ходить на работу.");
        }

        int capacity = 102;
        int seats = 60;
        int people = 62;

        if (people < seats) {
            System.out.println("Осталось " + (capacity - people) + " мест. Есть сидячие.");
        } else if (people >= seats && people < capacity) {
            System.out.println("Осталось " + (capacity - people) + " мест. Но только стоячие.");
        } else {
            System.out.println("Мест не осталось");
        }

        int one = 1;
        int two = 1;
        int three = 1;

        if (one > two && one > three) {
            System.out.println(one + " - самое большое число.");
        } else if (two > one && two > three) {
            System.out.println(two + " - самое большое число.");
        } else {
            System.out.println(three + " - самое большое число.");
        }

    }
}
