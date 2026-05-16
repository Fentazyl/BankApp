import java.util.Scanner;

public class Menu extends Account {
    Scanner scan = new Scanner(System.in);
    int choice;

    public void Registration(){
        System.out.println("Здраствуйте! Давайте познакомимся");
        System.out.print("Как вас зовут: ");
        name = scan.nextLine();
        System.out.println("Отлично! " + name + " очень приятно!");
        System.out.println("А теперь придумайте себе 4 значный пинкод");
        pincode = scan.nextInt();
        if (String.valueOf(pincode).length() == 4) {
            System.out.println("Отлично!");
            menu();
        } else {
            System.out.println("Пин код должен быть 4 значным!");
            return;
        }
    }

    public void menu() {
        while (true) {
            System.out.println("1: Информация о счете");
            System.out.println("2: Пополнить баланс");
            System.out.println("3: Снять деньги");
            System.out.println("4: Перевести деньги");
            System.out.println("5: История операций");
            choice = scan.nextInt();
            switch (choice) {
                case 1:
                    thisInfo();
                    break;
                case 2:
                    upToMoney();
                    break;
                case 3:
                    downToMoney();
                    break;
                case 4:
                    translation();
                    break;
                case 5:
                    operation();
                    break;
                default:
                    System.out.println("Вы сделали не правильный выбор");
                    return;
            }
        }
    }
}