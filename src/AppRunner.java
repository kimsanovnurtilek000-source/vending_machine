import enums.ActionLetter;
import model.*;
import payment.BillAcceptor;
import payment.CoinAcceptor;
import payment.PaymentAcceptor;
import util.UniversalArray;
import util.UniversalArrayImpl;

import java.util.Scanner;

public class AppRunner {

    private final UniversalArray<Product> products = new UniversalArrayImpl<>();

    private final PaymentAcceptor[] paymentAcceptors;

    private final Scanner scanner = new Scanner(System.in);

    private int balance = 0;

    private boolean isExit = false;

    private AppRunner() {
        products.addAll(new Product[]{
                new Water(ActionLetter.B, 20),
                new CocaCola(ActionLetter.C, 50),
                new Soda(ActionLetter.D, 30),
                new Snickers(ActionLetter.E, 80),
                new Mars(ActionLetter.F, 80),
                new Pistachios(ActionLetter.G, 130)
        });
        paymentAcceptors = new PaymentAcceptor[]{
                new CoinAcceptor(),
                new BillAcceptor()
        };
    }

    public static void run() {
        AppRunner app = new AppRunner();
        while (!app.isExit) {
            app.startSimulation();
        }
    }

    private void startSimulation() {
        print("В автомате доступны:");
        showProducts(products);

        print("Баланс: " + balance);

        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        allowProducts.addAll(getAllowedProducts().toArray());
        if (allowProducts.size() == 0) {
            print("Ничего не купишь, кидай еще");
        }
        chooseAction(allowProducts);

    }

    private UniversalArray<Product> getAllowedProducts() {
        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        for (int i = 0; i < products.size(); i++) {
            if (balance >= products.get(i).getPrice()) {
                allowProducts.add(products.get(i));
            }
        }
        return allowProducts;
    }

    private void chooseAction(UniversalArray<Product> products) {
        print(" a - Пополнить баланс");
        showActions(products);
        print(" h - Выйти");

        String input = fromConsole().trim();
        if (isExit) {
            return;
        }
        if (input.isEmpty()) {
            print("Вы ничего не ввели. Попробуйте еще раз.");
            return;
        }
        String action = input.substring(0, 1);

        if ("a".equalsIgnoreCase(action)) {
            topUpBalance();
            return;
        }
        if ("h".equalsIgnoreCase(action)) {
            isExit = true;
            return;
        }

        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            if (product.getActionLetter().getValue().equalsIgnoreCase(action)) {
                balance -= product.getPrice();
                print("Вы купили " + product.getName());
                return;
            }
        }

        if (findProduct(action) != null) {
            print("Недостаточно средств. Пополните баланс.");
        } else {
            print("Недопустимая буква. Попробуйте еще раз.");
        }
    }

    private Product findProduct(String letter) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getActionLetter().getValue().equalsIgnoreCase(letter)) {
                return products.get(i);
            }
        }
        return null;
    }

    private void topUpBalance() {
        print("Выберите способ оплаты:");
        for (int i = 0; i < paymentAcceptors.length; i++) {
            print(String.format(" %d - %s", i + 1, paymentAcceptors[i].getName()));
        }
        print(" 0 - Отмена");

        String input = fromConsole().trim();
        if (isExit) {
            return;
        }
        int choice;
        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            print("Нужно ввести номер способа оплаты.");
            return;
        }
        if (choice == 0) {
            return;
        }
        if (choice < 1 || choice > paymentAcceptors.length) {
            print("Такого способа оплаты нет.");
            return;
        }

        int amount = paymentAcceptors[choice - 1].accept(scanner);
        if (amount > 0) {
            balance += amount;
            print("Вы пополнили баланс на " + amount);
        }
    }

    private void showActions(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(String.format(" %s - %s", products.get(i).getActionLetter().getValue(), products.get(i).getName()));
        }
    }

    private String fromConsole() {
        if (!scanner.hasNextLine()) {
            isExit = true;
            return "";
        }
        return scanner.nextLine();
    }

    private void showProducts(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(products.get(i).toString());
        }
    }

    private void print(String msg) {
        System.out.println(msg);
    }
}
