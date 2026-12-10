package payment;

public class BillAcceptor extends CashAcceptor {

    public BillAcceptor() {
        super(20, 50, 100, 200, 500, 1000);
    }

    @Override
    public String getName() {
        return "Купюры";
    }
}
