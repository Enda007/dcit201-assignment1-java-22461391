# Question 4: Abstraction

## Trying new Notification(...)

Added to main:

```java
Notification n = new Notification("x", "y");
```

Compiler error:

```
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("x", "y");
                         ^
1 error
```

**Explanation:** Notification is abstract. It has methods with no body (getChannel(), isValidRecipient(), getCost()), so a plain Notification would not know how to do them. Only a concrete subclass can be created.

## Why an abstract class and an interface?

**Notification is an abstract class** because all channels share state (recipient and message), a constructor, getters and the same send() method. An interface cannot have instance fields or constructors, and it cannot have a final method.

**Schedulable is an interface** because it describes an ability that only some notifications have. SMS and email can be scheduled but push cannot. A class can extend only one class, but it can also implement interfaces.
