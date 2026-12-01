
class OutOfStockException extends Exception {
    int shortfall;

    OutOfStockException(int shortfall) {
        super("Insufficient stock. Shortfall: " + shortfall);
        this.shortfall = shortfall;
    }
}

class InvalidQuantityException extends Exception {
    InvalidQuantityException(String message) {
        super(message);
    }
}

class Warehouse {
    int stock = 10;

    void issue(String item, int qty)
            throws OutOfStockException, InvalidQuantityException {
        if (qty <= 0) {
            throw new InvalidQuantityException(
                "Quantity must be greater than zero."
            );
        }

        if (qty > stock) {
            throw new OutOfStockException(qty - stock);
        }

        stock -= qty;
        System.out.println(item + " issued: " + qty);
        System.out.println("Remaining stock: " + stock);
    }
}

public class StockIssue {
    public static void main(String[] args) {
        Warehouse w = new Warehouse();
        int[] requests = {3, 12, 0, 4};

        for (int qty : requests) {
            try {
                w.issue("Item", qty);
            } catch (OutOfStockException e) {
                System.out.println(e.getMessage());
            } catch (InvalidQuantityException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("All requests processed.");
    }
}
