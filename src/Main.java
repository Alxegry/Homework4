public class Main {
    public static void main(String[] args) {

//            Задача 1
        int age = 18;
        boolean adult = age >= 18;
        if (adult) {
            System.out.println("\nЕсли возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("\nЕсли возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }

//            Задача 2
        int temperature = 25;
        boolean cool = temperature < 5;
        if (cool) {
            System.out.println("\nНа улице холодно, нужно надеть шапку");
        } else {
            System.out.println("\nСегодня тепло, можно идти без шапки");
        }

//            Задача 3
        int speed = 60;
        boolean isFast = speed <= 60;
        if (isFast) {
            System.out.println("\nЕсли скорость " + speed + ", то можно ездить спокойно");
        } else {
            System.out.println("\nЕсли скорость " + speed + ", то придется заплатить штраф");
        }

//            Задача 4
        int age1 = 25;
        boolean howOld1 = age1 >= 2 && age1 <= 6;
        if (howOld1) {
            System.out.println("\nЕсли возраст человека равен " + age1 + ", то ему нужно ходить в детский сад");
        } else {
            boolean howOld2 = age1 >= 7 && age1 <= 17;
            if (howOld2) {
                System.out.println("\nЕсли возраст человека равен " + age1 + ", то ему нужно ходить в школу");
            } else {
                boolean howOld3 = age1 >= 18 && age1 <= 24;
                if (howOld3) {
                    System.out.println("\nЕсли возраст человека равен " + age1 + ", то ему нужно ходить в университет");
                } else {
                    boolean howOld4 = age1 > 24;
                    if (howOld4) {
                        System.out.println("\nЕсли возраст человека равен " + age1 + ", то ему нужно ходить на работу");
                    }
                }
            }
        }

//            Задача 5
        int childAge = 10;
        boolean howChildOld1 = childAge < 5;
        if (howChildOld1) {
            System.out.println("\nЕсли возраст ребенка равен " + childAge + ", то ему нельзя кататься на аттракционе");
        } else {
            boolean howChildOld2 = childAge >= 5 && childAge <= 14;
            if (howChildOld2) {
                System.out.println("\nЕсли возраст ребенка равен " + childAge + ", то ему можно кататься на аттракционе в сопровождении взрослого");
            } else {
                boolean howChildOld3 = childAge > 14;
                if (howChildOld3) {
                    System.out.println("\nЕсли возраст ребенка равен " + childAge + ", то ему можно кататься на аттракционе без сопровождения взрослого");
                }
            }
        }

//            Задача 6
        int passengers = 62;
        boolean howManyPassengers1 = passengers <= 60;
        if (howManyPassengers1) {
            System.out.println("\nЕсть сидячие места");
        } else {
            boolean howManyPassengers2 = passengers > 60 && passengers < 102;
            if (howManyPassengers2) {
                System.out.println("\nЕсть стоячие места");
            } else {
                boolean howManyPassengers3 = passengers >= 102;
                if (howManyPassengers3) {
                    System.out.println("\nВагон уже полностью забит");
                }
            }
        }

//            Задача 7
        int one = 3;
        int two = 8;
        int three = 5;
        if (one > two && one > three) {
            System.out.println("\n" + one + " наибольшее число");
        } else {
            if (two > one && two > three) {
                System.out.println("\n" + two + " наибольшее число");
            } else {
                if (three > one && three > two) {
                    System.out.println("\n" + three + " наибольшее число");
                }
            }
        }
    }
}