
import java.util.*;
import java.io.*;
import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.concurrent.*;

// ================= PRACTICAL 7: ANNOTATIONS =================

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Positive {
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface MaxLength {
    int value();
}

// ================= PRACTICAL 3: ADDRESS =================

class Address implements Cloneable, Serializable {
    String city;
    String state;

    Address(String city, String state) {
        this.city = city;
        this.state = state;
    }

    public Address clone() throws CloneNotSupportedException {
        return (Address) super.clone();
    }

    public String toString() {
        return city + ", " + state;
    }
}

// ================= PRACTICAL 2: CUSTOMER =================

class Customer implements Serializable {
    int customerId;
    String name;
    Address address;

    Customer(int customerId, String name, Address address) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
    }

    public String toString() {
        return customerId + " - " + name + " - " + address;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Customer) {
            Customer c = (Customer) obj;
            return customerId == c.customerId;
        }
        return false;
    }

    public int hashCode() {
        return customerId;
    }
}

// ================= PRACTICAL 5 AND 6: INTERFACES =================

interface Transactable {
    void deposit(long amount);
    void withdraw(long amount);
}

interface InterestBearing {
    double interestRate();

    default double calculateInterest(long balance) {
        return balance * interestRate() / 100;
    }
}

@FunctionalInterface
interface WithdrawRule {
    boolean check(long balance, long amount);
}

// ================= PRACTICAL 8: EXCEPTIONS =================

class InvalidAmountException extends RuntimeException {
    InvalidAmountException(String message) {
        super(message);
    }
}

class InsufficientBalanceException extends RuntimeException {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

// ================= PRACTICAL 5: ABSTRACT ACCOUNT =================

abstract class Account implements Transactable, Serializable, Cloneable {

    int accountNumber;

    @Positive
    protected long balance;

    @MaxLength(30)
    String accountType;

    Customer customer;

    ArrayList<String> transactions = new ArrayList<>();

    Account(int accountNumber, long balance,
            String accountType, Customer customer) {

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
        this.customer = customer;
    }

    public synchronized void deposit(long amount) {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than zero");
        }

        balance += amount;
        transactions.add("Deposited: " + amount);

        System.out.println("Deposit successful");
    }

    public synchronized void withdraw(long amount) {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than zero");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient balance");
        }

        balance -= amount;
        transactions.add("Withdrawn: " + amount);

        System.out.println("Withdrawal successful");
    }

    public long getBalance() {
        return balance;
    }

    public void showTransactions() {
        System.out.println("\nTransaction History:");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }

    public String toString() {
        return "\nAccount Number: " + accountNumber
                + "\nAccount Type: " + accountType
                + "\nBalance: " + balance
                + "\nCustomer: " + customer.name;
    }

    public Account clone() throws CloneNotSupportedException {
        Account copy = (Account) super.clone();

        copy.customer = new Customer(
                customer.customerId,
                customer.name,
                customer.address.clone()
        );

        copy.transactions = new ArrayList<>(transactions);

        return copy;
    }
}

// ================= PRACTICAL 5: SAVINGS ACCOUNT =================

class SavingsAccount extends Account implements InterestBearing {

    SavingsAccount(int number, long balance, Customer customer) {
        super(number, balance, "Savings", customer);
    }

    public double interestRate() {
        return 5.0;
    }
}

// ================= PRACTICAL 5: CURRENT ACCOUNT =================

class CurrentAccount extends Account {

    CurrentAccount(int number, long balance, Customer customer) {
        super(number, balance, "Current", customer);
    }
}

// ================= PRACTICAL 7: REFLECTION =================

class Validator {

    static void validate(Object obj) {

        Class<?> current = obj.getClass();

        while (current != null) {

            Field[] fields = current.getDeclaredFields();

            for (Field field : fields) {

                field.setAccessible(true);

                try {
                    Object value = field.get(obj);

                    if (field.isAnnotationPresent(Positive.class)) {
                        if (value instanceof Number
                                && ((Number) value).longValue() <= 0) {
                            System.out.println(
                                    field.getName() + " must be positive");
                        }
                    }

                    if (field.isAnnotationPresent(MaxLength.class)) {
                        MaxLength m =
                                field.getAnnotation(MaxLength.class);

                        if (value instanceof String
                                && ((String) value).length() > m.value()) {
                            System.out.println(
                                    field.getName() + " is too long");
                        }
                    }

                } catch (Exception e) {
                    System.out.println("Validation error");
                }
            }

            current = current.getSuperclass();
        }
    }
}

// ================= PRACTICAL 12: COLLECTIONS =================

class AccountStore {

    HashMap<Integer, Account> accounts = new HashMap<>();
    LinkedHashSet<String> customers = new LinkedHashSet<>();

    void addAccount(Account account) {
        accounts.put(account.accountNumber, account);
        customers.add(account.customer.name);
    }

    Account findAccount(int number) {
        return accounts.get(number);
    }

    void displayAccounts() {
        for (Account account : accounts.values()) {
            System.out.println(account);
        }
    }

    void displayCustomers() {
        System.out.println("Unique Customers: " + customers.size());

        for (String name : customers) {
            System.out.println(name);
        }
    }
}

// ================= PRACTICAL 13: GENERICS =================

class Repository<T> {

    ArrayList<T> items = new ArrayList<>();

    void add(T item) {
        items.add(item);
    }

    T get(int index) {
        return items.get(index);
    }

    int size() {
        return items.size();
    }

    void display() {
        for (T item : items) {
            System.out.println(item);
        }
    }
}

// ================= PRACTICAL 6: LAMBDA =================

class BankRules {

    static WithdrawRule normalRule =
            (balance, amount) -> amount > 0 && amount <= balance;

    static WithdrawRule minimumBalanceRule =
            (balance, amount) ->
                    amount > 0 && amount <= balance - 500;
}

// ================= PRACTICAL 11: FILE HANDLING =================

class BankFile {

    static void save(Account account) {

        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream("account.dat"));

            out.writeObject(account);
            out.close();

            System.out.println("Account saved successfully");

        } catch (IOException e) {
            System.out.println("Unable to save account");
        }
    }

    static Account load() {

        try {
            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream("account.dat"));

            Account account = (Account) in.readObject();
            in.close();

            return account;

        } catch (Exception e) {
            System.out.println("Unable to load account");
            return null;
        }
    }

    static void saveReport(Account account) {

        try {
            FileWriter writer = new FileWriter("report.txt");

            writer.write(account.toString());

            writer.close();

            System.out.println("Report created successfully");

        } catch (IOException e) {
            System.out.println("Unable to create report");
        }
    }
}

// ================= PRACTICAL 14: BANK SERVICE =================

class BankService {

    AccountStore store = new AccountStore();

    void addAccount(Account account) {
        store.addAccount(account);
    }

    void deposit(int number, long amount) {
        Account account = store.findAccount(number);

        if (account == null) {
            System.out.println("Account not found");
            return;
        }

        account.deposit(amount);
    }

    void withdraw(int number, long amount) {
        Account account = store.findAccount(number);

        if (account == null) {
            System.out.println("Account not found");
            return;
        }

        account.withdraw(amount);
    }

    void showBalance(int number) {
        Account account = store.findAccount(number);

        if (account == null) {
            System.out.println("Account not found");
        } else {
            System.out.println("Balance: " + account.getBalance());
        }
    }
}

// ================= PRACTICAL 10: THREADING =================

class TransactionQueue {

    Queue<String> queue = new LinkedList<>();

    synchronized void produce(String transaction) {
        queue.add(transaction);
        System.out.println("Produced: " + transaction);
        notify();
    }

    synchronized void consume() {

        try {
            while (queue.isEmpty()) {
                wait();
            }

            String transaction = queue.remove();
            System.out.println("Consumed: " + transaction);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

// ================= MAIN CLASS =================

public class MiniBank {

    static Scanner sc = new Scanner(System.in);

    static BankService bank = new BankService();

    static Customer customer = new Customer(
            1,
            "Rahul",
            new Address("Ahmedabad", "Gujarat")
    );

    static Account account =
            new SavingsAccount(101, 5000, customer);

    // Practical 4: Parsing
    static long readAmount(String value) {

        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            throw new InvalidAmountException("Invalid number");
        }
    }

    // Practical 10: Executor service
    static void threadExample() {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        executor.execute(() ->
                System.out.println("Transaction Task 1"));

        executor.execute(() ->
                System.out.println("Transaction Task 2"));

        executor.shutdown();
    }

    // Practical 14: Basic tests
    static void runTests() {

        Repository<String> test = new Repository<>();

        test.add("Account");

        if (test.size() == 1) {
            System.out.println("Test 1 Passed");
        } else {
            System.out.println("Test 1 Failed");
        }

        if (account.getBalance() >= 0) {
            System.out.println("Test 2 Passed");
        } else {
            System.out.println("Test 2 Failed");
        }
    }

    public static void main(String[] args) {

        bank.addAccount(account);

        int choice;

        do {

            System.out.println("\n========== MINIBANK ==========");
            System.out.println("1. Display Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Calculate Interest");
            System.out.println("7. Display All Accounts");
            System.out.println("8. Display Customers");
            System.out.println("9. Save Account");
            System.out.println("10. Load Account");
            System.out.println("11. Create Report");
            System.out.println("12. Clone Account");
            System.out.println("13. Validate Account");
            System.out.println("14. Thread Example");
            System.out.println("15. Run Basic Tests");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        System.out.println(account);
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        long depositAmount = sc.nextLong();

                        bank.deposit(101, depositAmount);
                        break;

                    case 3:
                        System.out.print("Enter amount: ");
                        long withdrawAmount = sc.nextLong();

                        bank.withdraw(101, withdrawAmount);
                        break;

                    case 4:
                        bank.showBalance(101);
                        break;

                    case 5:
                        account.showTransactions();
                        break;

                    case 6:
                        if (account instanceof InterestBearing) {

                            InterestBearing interest =
                                    (InterestBearing) account;

                            System.out.println(
                                    "Yearly Interest: "
                                    + interest.calculateInterest(
                                            account.getBalance()));
                        }
                        break;

                    case 7:
                        bank.store.displayAccounts();
                        break;

                    case 8:
                        bank.store.displayCustomers();
                        break;

                    case 9:
                        BankFile.save(account);
                        break;

                    case 10:
                        Account loaded = BankFile.load();

                        if (loaded != null) {
                            System.out.println(loaded);
                        }
                        break;

                    case 11:
                        BankFile.saveReport(account);
                        break;

                    case 12:
                        Account copy = account.clone();

                        System.out.println("Cloned Account:");
                        System.out.println(copy);
                        break;

                    case 13:
                        System.out.println("Checking account...");
                        Validator.validate(account);
                        break;

                    case 14:
                        threadExample();

                        TransactionQueue queue =
                                new TransactionQueue();

                        queue.produce("Deposit 1000");
                        queue.consume();
                        break;

                    case 15:
                        runTests();
                        break;

                    case 0:
                        System.out.println(
                                "Thank you for using MiniBank");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (InvalidAmountException
                    | InsufficientBalanceException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Something went wrong");
            }

        } while (choice != 0);

        sc.close();
    }
}