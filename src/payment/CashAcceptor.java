package payment;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Базовый класс для приемников наличных, которые принимают
 * только определенные номиналы.
 */
public abstract class CashAcceptor implements PaymentAcceptor {
    private final int[] denominations;

    protected CashAcceptor(int... denominations) {
        this.denominations = denominations;
    }

    @Override
    public int accept(Scanner scanner) {
        System.out.println("Принимаются номиналы: " + Arrays.toString(denominations));
        System.out.println("Введите номинал (0 - отмена):");
        String line = scanner.nextLine().trim();

        int value;
        try {
            value = Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Нужно ввести число.");
            return 0;
        }

        if (value == 0) {
            return 0;
        }
        if (!isAllowed(value)) {
            System.out.println("Автомат не принимает номинал " + value);
            return 0;
        }
        return value;
    }

    private boolean isAllowed(int value) {
        for (int denomination : denominations) {
            if (denomination == value) {
                return true;
            }
        }
        return false;
    }
}
