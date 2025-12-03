# Coupling in Java

## 📘 Overview

**Coupling** refers to how much one class depends on another in a software system.  
It measures the level of **interdependence between software components**.

Lower coupling leads to:
- More flexible code  
- Easier maintenance  
- Better testing  
- Higher scalability  

There are two main types:

1. **Tight Coupling**
2. **Loose Coupling**

---

## 🔒 1. Tight Coupling

### 🔹 Definition

Tight coupling means **one class is heavily dependent on another class’s specific implementation**.  
If one class changes, it may force changes in dependent classes.

### 🔹 Example

```java
public class OracleDatabase {
    public String getUserDetails() {
        return "Data from Oracle DB";
    }
}

public class UserManager {
    private OracleDatabase oracleDatabase = new OracleDatabase();

    public String getUserInfo() {
        return oracleDatabase.getUserDetails();
    }
}
In this example:

UserManager depends directly on OracleDatabase

Changing the database provider requires changing UserManager

❌ Problems with Tight Coupling
Hard to maintain

Difficult to change implementation

Difficult to test

Low reusability

Violates the Open/Closed Principle

🧠 Characteristics
Uses concrete classes directly

No abstraction layer

High dependency between modules

Rigid and fragile design

🔓 2. Loose Coupling
🔹 Definition
Loose coupling means classes depend on abstractions (interfaces) rather than concrete implementations.
This allows code to be more flexible, scalable, and easier to test.

🔹 Example
java
Copy code
public interface UserDataProvider {
    String getUserDetails();
}

public class OracleDataProvider implements UserDataProvider {
    @Override
    public String getUserDetails() {
        return "Data from Oracle DB";
    }
}

public class MySqlDataProvider implements UserDataProvider {
    @Override
    public String getUserDetails() {
        return "Data from MySQL DB";
    }
}
java
Copy code
public class UserManager {
    private UserDataProvider userDataProvider;

    public UserManager(UserDataProvider userDataProvider) {
        this.userDataProvider = userDataProvider;
    }

    public String getUserInfo() {
        return userDataProvider.getUserDetails();
    }
}
Here:

UserManager depends on an interface, not a specific class

You can plug in any implementation without modifying the class

✔️ Benefits of Loose Coupling
Easy to change implementation

Easy to test (can mock dependencies)

Supports dependency injection

Promotes modular and scalable architecture

Follows SOLID principles

🧠 Characteristics
Uses interfaces or abstract classes

Low dependency between components

Easy to extend and maintain

🆚 Tight vs Loose Coupling
Feature	Tight Coupling	Loose Coupling
Dependency	High	Low
Uses abstraction	❌ No	✔️ Yes
Flexibility	Low	High
Unit Testing	Hard	Easy
Maintenance	Costly	Simple
Design quality	Poor	Good

🧪 Example Usage
java
Copy code
public class Main {
    public static void main(String[] args) {
        UserDataProvider provider = new OracleDataProvider();
        UserManager userManager = new UserManager(provider);

        System.out.println(userManager.getUserInfo());
    }
}
⭐ Switch implementation easily
java
Copy code
UserDataProvider provider = new MySqlDataProvider();
No changes required in UserManager!

🔧 How to Achieve Loose Coupling in Java
Techniques that help reduce coupling:

Use interfaces & abstractions

Use dependency injection

Apply inversion of control

Follow SOLID principles

Use design patterns like:

Strategy

Factory

Observer

Dependency Injection

🧠 Why Loose Coupling Matters
Loose coupling makes your software:

Modular

Scalable

Testable

Maintainable

Reusable

Modern frameworks (e.g., Spring) encourage loose coupling as a core design principle using Dependency Injection (DI).

📚 Summary
Coupling refers to dependency between components

Tight coupling = direct dependency, rigid code

Loose coupling = abstraction, flexible code

Prefer interfaces + DI

Improves testing, reusability, and maintenance

🔥 Final Thoughts
Loose coupling is not just a design technique — it is a mindset for building clean, flexible, and scalable software.
It enables teams to build large, complex systems that are easy to expand and maintain over time.
