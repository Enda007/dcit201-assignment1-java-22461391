# Question 2: Inheritance

## Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

## Overriding getRegistrationNumber() in Taxi

Added to Taxi:

```java
@Override
public String getRegistrationNumber() { return "X"; }
```

Compiler error:

```
Taxi.java:23: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

**Explanation:** getRegistrationNumber() is declared `final` in Vehicle. A final method cannot be overridden, so the compiler rejects it. This guarantees that every vehicle reports its registration number in the same way.
