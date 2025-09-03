//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int year = 2021;
        printLeapIsYear(year);

        int clientOS = 0;
        int clientDeviceYear = 2024;
        suggestAppVersion(clientOS, clientDeviceYear);


        int deliveryDistance = 95;
        int deliveryDays = calculateDeliveryDays(deliveryDistance);
        if (deliveryDays > 0) {
            System.out.println("Потребуется дней: " + deliveryDays);
        } else {
            System.out.println("Доставки нет");
        }

    }

    public static void printLeapIsYear(int year) {
        if ((year % 4 == 0 && year % 100 != 100) || year % 400 == 0) {
            System.out.println(year + "...  год — високосный год");
        } else {
            System.out.println(year + "... год — невисокосный год");
        }
    }


    public static void suggestAppVersion(int clientOs, int clientDeviceYear) {
        int currentYear = 2024;
        boolean isOldDevice = clientDeviceYear < currentYear;
        if (clientOs == 0) {
            if (isOldDevice) {
                System.out.println("Установите облегченную версию приложения для iOS по ссылке");
            } else {
                System.out.println("Установите обычную версию приложения для iOS по ссылке");
            }
        } else if (clientOs == 1) {
            if (isOldDevice) {
                System.out.println("Установите облегченную версию приложения для Android по ссылке");
            } else {
                System.out.println("Установите обычную версию приложения для Android по ссылке");
            }
        } else {
            System.out.println("Неизвестная операционная система. Пожалуйста, обновите приложение.");
        }
    }

    public static int calculateDeliveryDays(int deliveryDistance) {
        if (deliveryDistance <= 20) {
            return 1;
        } else if (deliveryDistance <= 60) {
            return 2;
        } else if (deliveryDistance <= 100) {
            return 3;
        } else {
            return 0;
        }
    }
}






