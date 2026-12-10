package payment;

public class CoinAcceptor extends CashAcceptor {

    public CoinAcceptor() {
        super(1, 3, 5, 10);
    }

    @Override
    public String getName() {
        return "Монеты";
    }
}
