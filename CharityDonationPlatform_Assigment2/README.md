# Charity Donation Platform — Assignment 2

Java OOP console project continuing Assignment 1.

## Requirements demonstrated
- Data abstraction: abstract parent class `BaseEntity`.
- Encapsulation: private fields and controlled access through methods.
- Inheritance: `Donor`, `Charity`, and `Donation` extend `BaseEntity`.
- Polymorphism: a `BaseEntity[]` stores different child-class objects and invokes overridden `toString()`.
- Data pool: `DonationManager` stores donations in an `ArrayList`.
- Search: `findById`.
- Filtering: `filterByMinimumAmount`, `filterByPurpose`.
- Sorting: ascending and descending by amount.
- Method overriding: `toString()` in child classes; `equals()` and `hashCode()` in `BaseEntity`.

## Run
```bash
javac -d out src/com/charity/*.java
java -cp out com.charity.Main
```

This educational project stores data in memory. It does not use a database or process real payments.
