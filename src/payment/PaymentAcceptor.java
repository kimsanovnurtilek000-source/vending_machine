package payment;

import java.util.Scanner;

public interface PaymentAcceptor {

    String getName();

    int accept(Scanner scanner);
}
