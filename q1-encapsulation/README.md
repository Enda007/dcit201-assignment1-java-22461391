# Question 1: Encapsulation

**Why is there no setBalance()?** The balance should only change for a real reason: a deposit, withdrawal or transfer. Those methods check the rules and count the transaction. A setBalance() would let any code set any value and skip all of that.

**Why is there no getPin()?** Other code never needs to see the PIN. It only needs to know whether a PIN is correct, and withdraw(), transfer() and changePin() check that inside the class. A getter would let any code read the PIN and use it.

**What if balance were public?** Code could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. That creates or destroys money, ignores the PIN and daily limit, and leaves no transaction counted.

Note: a transfer counts as one transaction for the sender and one for the receiver, because it is a withdraw() on one and a deposit() on the other.
