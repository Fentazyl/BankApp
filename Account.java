import java.util.ArrayList;
import java.util.Scanner;

public class Account {
    String name;
    int money = 0;
    int pincode;
    Scanner scan = new Scanner(System.in);
    ArrayList<String> spisok = new ArrayList<>();
    void account(String name, int money) {
        this.name = name;
        this.money = money;
    }

    public void thisInfo() {
        System.out.println(name + ", у вас на балансе " + money + " рублей");
    }

    public void upToMoney() {
        System.out.print("На сколько вы хотите пополнить баланс: ");
        int g = scan.nextInt();
        money += g;
        System.out.println("Теперь у вас на счету: " + money + " рублей");
        spisok.add("Вы пополнили счет на: " + g);
    }

    public void downToMoney() {
        System.out.print("Сколько вы хотите снять со счета: ");
        int g = scan.nextInt();
        if (money >= g) {
            money -= g;
            System.out.println("Вы сняли " + g + " рублей со счета");
            System.out.println("Теперь у вас на счету: " + money + " рублей");
        } else {
            System.out.println("У вас не хватает денег на счету!");
            System.out.println("Ваш баланс: " + money + " рублей");
        }
        spisok.add("Вы сняли деньги в размере: " + g);
    }

    public void translation() {
        System.out.print("Введите номер телефона (пример: 8913777666): ");
        int h = scan.nextInt();

        if (String.valueOf(h).length() == 10) {
            System.out.print("Сколько вы хотите перевести: ");
            int g = scan.nextInt();
            if (money >= g) {
                scan.nextLine();
                System.out.println("Вы уверены что хотите перевести " + g + " рублей номеру " + h);
                System.out.print("Введите да или нет: ");
                String k = scan.nextLine();
                if (k.equals("да")) {
                    money -= g;
                    System.out.println("Перевод совершен!");
                    System.out.println("Остаток на счету: " + money + " рублей");
                    spisok.add("Вы перевели: " + g + "на номер " + h);
                } else {
                    System.out.println("Перевод отменен");
                }
            } else {
                System.out.println("Недостаточно средств на счету!");
            }
        } else {
            System.out.println("Вы ввели неправильный номер телефона!");
        }
    }

    public void operation(){
        System.out.println(spisok);
    }

}