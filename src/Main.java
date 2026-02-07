public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Mentor");
        System.out.println();

        System.out.println("Задача№1");
        int clientOS = 0;
        if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке!");
        } else if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке!");
        } System.out.println();

        System.out.println("Задача№2");
        int clientDeviceYear = 2017;

        if (clientOS == 0 && clientDeviceYear < 2015) {
            System.out.println("Если ваш телефон " + clientDeviceYear +
                    " года, то установите облегченную версию приложения для iOS по ссылке!");
        } else if (clientOS == 0 && clientDeviceYear >= 2015){
            System.out.println("Если ваш телефон " + clientDeviceYear +
                    " года, то установите версию приложения для iOS по ссылке!");
        } else if (clientOS == 1 && clientDeviceYear < 2015) {
            System.out.println("Если ваш телефон " + clientDeviceYear +
                    " года, то установите облегченную версию приложения для Android по ссылке!");
        } else if (clientOS == 1 && clientDeviceYear >= 2015) {
            System.out.println("Если ваш телефон " + clientDeviceYear +
                    " года, то установите версию приложения для Android по ссылке!");
        } System.out.println();

        System.out.println("Задача№3");
        int year = 1656;

        if (year < 1584) {
            System.out.println(year + " год не является високосным!");
        } else if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(year + " год является високосным!");
        } else {
            System.out.println(year + " год не является високосным!");
        } System.out.println();

        System.out.println("Задача№4");
        int deliveryDistance = 76;
        int deliveryDays = 1;
        if (deliveryDistance > 100) {
            System.out.println("Доставки нет!");
        } else if (deliveryDistance > 60) {
            deliveryDays += 2;
            System.out.println("Потребуется дней: " + deliveryDays);
        } else if (deliveryDistance > 20) {
            deliveryDays += 1;
            System.out.println("Потребуется дней: " + deliveryDays);
        } else {
            System.out.println("Потребуется дней: " + deliveryDays);
        } System.out.println();

        System.out.println("Задача№5");
        int monthNumber = 17;
        switch (monthNumber){
            case 1:
            case 2:
            case 12:
                System.out.println(monthNumber+ "й месяц - Зима!");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println(monthNumber+ "й месяц - Весна!");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println(monthNumber+ "й месяц - Лето!");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println(monthNumber+ "й месяц - Осень!");
                break;
            default:
                System.out.println(monthNumber+ "й. Такого месяца нет!");
        } System.out.println();
        System.out.println("Finished! Thanks!");

    }
}