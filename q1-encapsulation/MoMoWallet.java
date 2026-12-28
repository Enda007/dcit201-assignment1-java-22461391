// Name: ADANE EDWIN NANA ADARKWA YIADOM | Student ID: 22461391 | Question 1

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        // "0\\d{9}" means a 0 followed by exactly 9 more digits
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
    }

    // Private helper so the PIN rule is written only once
    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        // this.pin is the stored PIN; pin is the one the caller typed
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance
                || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        // withdraw() succeeded, so amount > 0 and this deposit will succeed
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        pin = newPin;
        return true;
    }

    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    public String getMaskedPhone() {
        // first 3 digits + **** + digits from index 7 to the end
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
