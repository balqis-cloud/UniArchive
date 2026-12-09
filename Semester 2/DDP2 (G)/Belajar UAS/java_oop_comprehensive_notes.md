# Java OOP — Comprehensive Course Notes
> Covers: Basic Control Flow · Arrays & OO · Class Diagrams · OO Principles · Inheritance & Polymorphism · I/O & Exception · Abstract & Interface · Generics & Declaratives · Crazy Eight Problem

---

## Topic 1 — Basic Control Flow

### 1.1 What Is Control Flow?
Control flow is the order in which individual statements, instructions, or function calls are executed. Without it, a program runs top-to-bottom with no decision-making or repetition.

### 1.2 Conditional Statements

#### `if / else if / else`
```java
int score = 75;

if (score >= 90) {
    System.out.println("A");
} else if (score >= 75) {
    System.out.println("B");       // executes this
} else if (score >= 60) {
    System.out.println("C");
} else {
    System.out.println("Fail");
}
```

**Key rules:**
- Conditions are evaluated top-down; the first `true` branch executes, the rest are skipped.
- The `else` block is a catch-all; it runs only if ALL preceding conditions are false.
- Curly braces `{}` are optional for single-line bodies, but always use them — omitting them is a common source of bugs.

#### `switch / case`
```java
int day = 3;

switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
    case 3:
        System.out.println("Wednesday");   // executes this
        break;
    default:
        System.out.println("Other");
}
```

**Key rules:**
- `switch` works on: `int`, `char`, `String`, `enum` (not `boolean`, not `double`).
- **`break` is mandatory** to exit the switch. Without it, execution "falls through" to the next case.
- `default` is optional but recommended.

**Fall-through (intentional use):**
```java
switch (day) {
    case 6:
    case 7:
        System.out.println("Weekend");   // runs for both 6 and 7
        break;
}
```

### 1.3 Loops

#### `for` loop — use when you know the iteration count
```java
for (int i = 0; i < 5; i++) {
    System.out.println("i = " + i);
}
// Output: 0 1 2 3 4
```
Structure: `for (initialization; condition; update)`

#### `while` loop — use when condition-based, count unknown
```java
int n = 1;
while (n <= 100) {
    n *= 2;
}
System.out.println(n);  // 128
```

#### `do-while` loop — executes body AT LEAST once
```java
int input;
do {
    System.out.println("Enter a positive number:");
    input = scanner.nextInt();
} while (input <= 0);
```

#### Enhanced `for-each` — for iterating arrays/collections
```java
int[] arr = {10, 20, 30, 40};
for (int val : arr) {
    System.out.println(val);
}
```

### 1.4 Loop Control Keywords

| Keyword | Effect |
|---|---|
| `break` | Exit the loop immediately |
| `continue` | Skip current iteration, go to next |
| `return` | Exit the entire method |

```java
for (int i = 0; i < 10; i++) {
    if (i == 3) continue;   // skips 3
    if (i == 7) break;      // stops at 7
    System.out.print(i + " ");
}
// Output: 0 1 2 4 5 6
```

### 1.5 Nested Loops
```java
for (int i = 1; i <= 3; i++) {
    for (int j = 1; j <= 3; j++) {
        System.out.print(i * j + "\t");
    }
    System.out.println();
}
```

**Common mistake:** Using `break` inside a nested loop only breaks the innermost loop, not all loops. To break outer loops, use labeled breaks:
```java
outer:
for (int i = 0; i < 5; i++) {
    for (int j = 0; j < 5; j++) {
        if (j == 2) break outer;  // breaks BOTH loops
    }
}
```

### 1.6 Ternary Operator
A compact if-else for simple assignments:
```java
int max = (a > b) ? a : b;
// Equivalent to:
// if (a > b) max = a;
// else max = b;
```

---

## Topic 2 — Arrays with Object-Oriented Programming

### 2.1 Arrays — Fundamentals

An array is a fixed-size, ordered collection of elements of the same type.

```java
// Declaration + allocation
int[] numbers = new int[5];         // {0, 0, 0, 0, 0} by default

// Declaration + initialization
String[] names = {"Alice", "Bob", "Charlie"};

// Access by index (0-based)
System.out.println(names[0]);       // Alice
System.out.println(names.length);   // 3 (property, not a method)
```

**Common pitfall:** Accessing `arr[arr.length]` throws `ArrayIndexOutOfBoundsException`. Valid indices are `0` to `length - 1`.

### 2.2 Traversal Patterns
```java
int[] arr = {5, 3, 8, 1, 9, 2};

// Find max
int max = arr[0];
for (int i = 1; i < arr.length; i++) {
    if (arr[i] > max) max = arr[i];
}

// Sum
int sum = 0;
for (int val : arr) sum += val;

// Copy (wrong vs right)
int[] wrong = arr;          // same reference, NOT a copy
int[] correct = arr.clone(); // actual copy
// Or: System.arraycopy(arr, 0, correct, 0, arr.length);
```

### 2.3 2D Arrays
```java
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};

System.out.println(matrix[1][2]);   // 6 (row 1, col 2)
System.out.println(matrix.length);  // 3 (rows)
System.out.println(matrix[0].length); // 3 (cols)

// Traverse 2D array
for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) {
        System.out.print(matrix[i][j] + " ");
    }
    System.out.println();
}
```

### 2.4 Arrays with OOP — Object Arrays

```java
class Student {
    String name;
    int grade;

    Student(String name, int grade) {
        this.name  = name;
        this.grade = grade;
    }

    void display() {
        System.out.println(name + ": " + grade);
    }
}

// Array of objects
Student[] students = new Student[3];
students[0] = new Student("Ali",   85);
students[1] = new Student("Budi",  92);
students[2] = new Student("Citra", 78);

// Iterate
for (Student s : students) {
    s.display();
}
```

**Important:** An uninitialized object array contains `null` references. Calling a method on a `null` element throws `NullPointerException`.

### 2.5 Sorting Object Arrays

```java
import java.util.Arrays;
import java.util.Comparator;

// Sort students by grade descending
Arrays.sort(students, Comparator.comparingInt(s -> -s.grade));

// Or using lambda:
Arrays.sort(students, (a, b) -> b.grade - a.grade);
```

### 2.6 ArrayList vs Array

| Feature   | `int[]` / `Object[]`  | `ArrayList<T>`                |
|---        |---                    |---                            |
| Size      | Fixed at creation     | Dynamic                       |
| Type      | Primitives allowed    | Objects only (use wrappers)   |
| Add/remove| Manual shifting       | Built-in                      |
| Syntax    | `arr[i]`              | `list.get(i)`                 |

```java
import java.util.ArrayList;

ArrayList<Student> list = new ArrayList<>();
list.add(new Student("Dana", 88));
list.add(new Student("Eka",  91));
list.remove(0);
System.out.println(list.size());    // 1
```

---

## Topic 3 — Class Diagrams (UML)

### 3.1 Purpose
A class diagram visually represents the structure of a system — its classes, attributes, methods, and the relationships between them. It is a blueprint before writing code.

### 3.2 Class Box Structure
```
┌──────────────────────┐
│      ClassName       │  ← Class name (bold, centered)
├──────────────────────┤
│ - attribute1: Type   │  ← Attributes section
│ # attribute2: Type   │
│ + attribute3: Type   │
├──────────────────────┤
│ + method1(): RetType │  ← Methods section
│ - method2(p: Type)   │
└──────────────────────┘
```

### 3.3 Visibility Modifiers

| Symbol | Modifier | Meaning |
|---|---|---|
| `+` | `public` | Accessible from anywhere |
| `-` | `private` | Accessible only within the class |
| `#` | `protected` | Accessible within class and subclasses |
| `~` | package | Accessible within the same package |

### 3.4 Relationships

#### Inheritance (IS-A) — solid line with hollow arrowhead
```
Animal ◁────── Dog
```
`Dog` extends `Animal`. Arrow points to the parent.

#### Interface Realization — dashed line with hollow arrowhead
```
Flyable ◁- - - - Bird
```
`Bird` implements `Flyable`.

#### Association — solid line, optional arrows
```
Student ──────── Course
```
A student is associated with a course.

#### Aggregation (HAS-A, weak) — solid line with hollow diamond
```
Library ◇──────── Book
```
Books can exist without the library.

#### Composition (HAS-A, strong) — solid line with filled diamond
```
House ◆──────── Room
```
Rooms cannot exist without the house.

#### Dependency (USES-A) — dashed arrow
```
OrderService - - → EmailService
```
`OrderService` uses `EmailService` temporarily.

### 3.5 Multiplicity

| Notation | Meaning |
|---|---|
| `1` | Exactly one |
| `0..1` | Zero or one |
| `*` or `0..*` | Zero or more |
| `1..*` | One or more |
| `2..5` | Between two and five |

Example: `Student 1..* ───── 1..* Course` means a student takes many courses, and each course has many students.

### 3.6 Class Diagram → Java Code Mapping

```
┌───────────────────────────┐
│         Account           │
├───────────────────────────┤
│ - balance: double         │
│ - owner: String           │
├───────────────────────────┤
│ + deposit(amount: double) │
│ + getBalance(): double    │
└───────────────────────────┘
```

Translates to:
```java
public class Account {
    private double balance;
    private String owner;

    public void deposit(double amount) {
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
```

---

## Topic 4 — Object-Oriented Principles

### 4.1 The Four Pillars

#### 1. Encapsulation
**Definition:** Bundling data (fields) and the methods that operate on it into a single unit (class), and restricting direct access to the data.

**Why:** Prevents external code from putting an object in an invalid state.

```java
public class BankAccount {
    private double balance;   // hidden

    public void deposit(double amount) {
        if (amount > 0) balance += amount;   // validated
    }

    public double getBalance() {
        return balance;   // read-only access
    }
    // No setter for balance → only deposit/withdraw can change it
}
```

**Without encapsulation** (bad):
```java
account.balance = -9999;   // invalid state, nothing stops this
```

#### 2. Abstraction
**Definition:** Hiding implementation complexity and exposing only what is necessary. The user knows WHAT something does, not HOW.

```java
// User calls this:
double result = Math.sqrt(144);   // 12.0
// User doesn't need to know the algorithm inside Math.sqrt()
```

In OOP, abstraction is enforced via abstract classes and interfaces (see Topic 7).

#### 3. Inheritance
**Definition:** A class (child/subclass) acquires properties and behaviors of another class (parent/superclass). Promotes code reuse.

```java
class Animal {
    String name;
    void eat() { System.out.println(name + " is eating"); }
}

class Dog extends Animal {
    void bark() { System.out.println(name + " barks!"); }
}

Dog d = new Dog();
d.name = "Rex";
d.eat();    // inherited from Animal
d.bark();   // Dog's own method
```

#### 4. Polymorphism
**Definition:** "Many forms." The ability of a single reference type to behave differently based on the actual object it points to.

```java
Animal a = new Dog();   // Dog IS-A Animal
a.eat();                // calls Dog's version if overridden
```

Covered in depth in Topic 5.

### 4.2 SOLID Principles (Advanced OO Design)

| Letter | Principle | Core Idea |
|---|---|---|
| S | Single Responsibility | A class should have only ONE reason to change |
| O | Open/Closed | Open for extension, closed for modification |
| L | Liskov Substitution | Subclasses must be usable where their parent is expected |
| I | Interface Segregation | Don't force classes to implement methods they don't need |
| D | Dependency Inversion | Depend on abstractions, not concrete implementations |

**Single Responsibility — practical example:**
```java
// BAD: one class does too much
class User {
    void login() { ... }
    void saveToDatabase() { ... }   // should be separate
    void sendWelcomeEmail() { ... } // should be separate
}

// GOOD
class User        { void login() { ... } }
class UserRepository { void save(User u) { ... } }
class EmailService   { void sendWelcome(User u) { ... } }
```

### 4.3 `this` Keyword
`this` refers to the current object instance.

```java
class Person {
    String name;

    Person(String name) {
        this.name = name;   // "this.name" = field, "name" = parameter
    }

    Person getInstance() {
        return this;   // return the current object
    }
}
```

### 4.4 `static` Keyword
`static` members belong to the CLASS, not any individual object.

```java
class Counter {
    private static int count = 0;   // shared across all instances
    private int id;

    Counter() {
        count++;
        this.id = count;
    }

    static int getCount() { return count; }
}

Counter c1 = new Counter();
Counter c2 = new Counter();
System.out.println(Counter.getCount());   // 2
```

**Rules:**
- Static methods CANNOT access instance fields or call instance methods directly.
- Static methods CAN be called without creating an object: `ClassName.method()`.

### 4.5 Constructors

```java
class Point {
    int x, y;

    Point() { this(0, 0); }                // no-arg → delegates to below
    Point(int x, int y) { this.x = x; this.y = y; }  // main constructor
}
```

`this()` calls another constructor in the same class. Must be the first statement.

---

## Topic 5 — Inheritance & Polymorphism

### 5.1 Inheritance Deep Dive

```java
class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void move() {
        System.out.println(brand + " moves at " + speed + " km/h");
    }
}

class Car extends Vehicle {
    int doors;

    Car(String brand, int speed, int doors) {
        super(brand, speed);   // MUST call parent constructor
        this.doors = doors;
    }

    @Override
    void move() {
        System.out.println(brand + " drives at " + speed + " km/h with " + doors + " doors");
    }
}
```

**`super` keyword:**
- `super(...)` — call parent constructor (must be first statement in child constructor)
- `super.method()` — call parent's version of an overridden method
- `super.field` — access parent field (if not private)

### 5.2 Method Overriding vs Overloading

| Feature | Overriding | Overloading |
|---|---|---|
| Where | Subclass | Same class |
| Signature | Same name, same params | Same name, different params |
| Return type | Same (or covariant) | Can differ |
| Binding | Runtime (dynamic) | Compile-time (static) |
| Annotation | `@Override` | None needed |

**Overriding:**
```java
class Animal  { void sound() { System.out.println("..."); } }
class Cat extends Animal {
    @Override
    void sound() { System.out.println("Meow"); }   // overrides
}
```

**Overloading:**
```java
class Printer {
    void print(String s)    { System.out.println(s); }
    void print(int n)       { System.out.println(n); }
    void print(String s, int n) { System.out.println(s + n); }
}
```

### 5.3 Polymorphism — Runtime Polymorphism

```java
Animal[] animals = {
    new Dog(),
    new Cat(),
    new Bird()
};

for (Animal a : animals) {
    a.sound();   // calls Dog's, Cat's, or Bird's version respectively
}
```

The actual method called is determined at **runtime** based on the actual object type — this is called **dynamic dispatch**.

### 5.4 Upcasting & Downcasting

```java
Animal a = new Dog();   // upcasting — automatic, safe
Dog d = (Dog) a;        // downcasting — explicit cast, may throw ClassCastException

// Always check before downcasting:
if (a instanceof Dog) {
    Dog dog = (Dog) a;
    dog.bark();
}
```

**Java 16+ pattern matching:**
```java
if (a instanceof Dog dog) {
    dog.bark();   // no explicit cast needed
}
```

### 5.5 Access Rules in Inheritance

| Modifier | Same Class | Same Package | Subclass | Everywhere |
|---|---|---|---|---|
| `private` | ✅ | ❌ | ❌ | ❌ |
| package-private | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

### 5.6 `final` in Inheritance

```java
final class Singleton { }        // Cannot be subclassed

class Parent {
    final void display() { }     // Cannot be overridden in child
}
```

### 5.7 Constructor Chain in Inheritance

```java
class A {
    A() { System.out.println("A constructor"); }
}
class B extends A {
    B() {
        super();   // automatically inserted if not written
        System.out.println("B constructor");
    }
}
class C extends B {
    C() { System.out.println("C constructor"); }
}

new C();
// Output:
// A constructor
// B constructor
// C constructor
```

Constructors run **top-down** (parent before child).

---

## Topic 6 — I/O and Exception Handling

### 6.1 Console I/O

```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);

String name  = sc.nextLine();   // reads whole line
int    age   = sc.nextInt();    // reads integer
double price = sc.nextDouble(); // reads double

// WARNING: nextInt() does NOT consume the newline character.
// After nextInt(), call sc.nextLine() to clear the buffer before the next nextLine().
sc.nextInt();
sc.nextLine();  // consume leftover newline
String next = sc.nextLine();  // now reads correctly
```

**Output:**
```java
System.out.print("No newline");
System.out.println("With newline");
System.out.printf("Name: %s, Age: %d, GPA: %.2f%n", name, age, gpa);
```

### 6.2 File I/O

```java
import java.io.*;

// Writing to file
try (FileWriter fw = new FileWriter("output.txt");
     BufferedWriter bw = new BufferedWriter(fw)) {
    bw.write("Hello, file!");
    bw.newLine();
}

// Reading from file
try (FileReader fr = new FileReader("output.txt");
     BufferedReader br = new BufferedReader(fr)) {
    String line;
    while ((line = br.readLine()) != null) {
        System.out.println(line);
    }
}
```

`try-with-resources` automatically closes streams — always use it over manual `finally` blocks.

### 6.3 Exception Hierarchy

```
Throwable
├── Error                   ← JVM-level, don't catch these (OutOfMemoryError)
└── Exception
    ├── RuntimeException    ← Unchecked (compiler doesn't force handling)
    │   ├── NullPointerException
    │   ├── ArrayIndexOutOfBoundsException
    │   ├── ClassCastException
    │   └── ArithmeticException
    └── IOException         ← Checked (must handle or declare)
        └── FileNotFoundException
```

**Checked exceptions** — must be caught or declared with `throws`.
**Unchecked exceptions** — runtime errors, usually indicate programming bugs.

### 6.4 try-catch-finally

```java
try {
    int result = 10 / 0;                    // ArithmeticException
} catch (ArithmeticException e) {
    System.out.println("Math error: " + e.getMessage());
} catch (Exception e) {
    System.out.println("General error: " + e.getMessage());
} finally {
    System.out.println("This ALWAYS runs");  // cleanup code
}
```

**Rules:**
- `catch` blocks are checked in order; put more specific exceptions BEFORE general ones.
- `finally` runs regardless of whether an exception occurred.
- If `finally` has a `return`, it overrides any `return` in `try/catch`.

### 6.5 Multi-catch (Java 7+)
```java
catch (IOException | SQLException e) {
    System.out.println("IO or SQL error: " + e.getMessage());
}
```

### 6.6 Throwing Exceptions

```java
public void setAge(int age) {
    if (age < 0 || age > 150) {
        throw new IllegalArgumentException("Invalid age: " + age);
    }
    this.age = age;
}
```

### 6.7 Custom Exceptions

```java
// Checked custom exception
public class InsufficientFundsException extends Exception {
    private double amount;

    public InsufficientFundsException(double amount) {
        super("Insufficient funds. Short by: " + amount);
        this.amount = amount;
    }

    public double getAmount() { return amount; }
}

// Using it:
public void withdraw(double amount) throws InsufficientFundsException {
    if (amount > balance) {
        throw new InsufficientFundsException(amount - balance);
    }
    balance -= amount;
}
```

### 6.8 `throws` Declaration

```java
// Caller MUST handle this checked exception
public void readFile(String path) throws IOException {
    FileReader fr = new FileReader(path);   // may throw FileNotFoundException
    // ...
}
```

---

## Topic 7 — Abstract Classes and Interfaces

### 7.1 Abstract Classes

An abstract class **cannot be instantiated** directly. It exists solely to be extended.

```java
public abstract class Shape {
    String color;

    Shape(String color) { this.color = color; }

    // Abstract method — subclass MUST implement this
    public abstract double area();

    // Concrete method — subclass inherits this
    public void display() {
        System.out.println(color + " shape with area: " + area());
    }
}

public class Circle extends Shape {
    double radius;

    Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
```

**Rules:**
- If a class has at least one abstract method → it must be declared `abstract`.
- If a class extends an abstract class and doesn't implement all abstract methods → it must also be `abstract`.
- Abstract classes CAN have constructors (called via `super()`).
- Abstract classes CAN have instance fields and concrete methods.

### 7.2 Interfaces

An interface is a **pure contract** — it declares WHAT methods a class must have, with no implementation (historically). It represents a capability.

```java
public interface Drawable {
    void draw();                      // implicitly public abstract
    double getArea();
}

public interface Resizable {
    void resize(double factor);
}
```

A class implements an interface:
```java
public class Rectangle extends Shape implements Drawable, Resizable {
    double width, height;

    Rectangle(String color, double w, double h) {
        super(color);
        this.width = w;
        this.height = h;
    }

    @Override public double area()   { return width * height; }
    @Override public void draw()     { System.out.println("Drawing rectangle"); }
    @Override public void resize(double f) { width *= f; height *= f; }
}
```

**Interface features (Java 8+):**
```java
public interface Logger {
    void log(String message);       // abstract — must implement

    default void logInfo(String m) {    // default — optional to override
        log("[INFO] " + m);
    }

    static Logger consoleLogger() {    // static factory method
        return msg -> System.out.println(msg);
    }
}
```

### 7.3 Abstract Class vs Interface — Decision Guide

| Feature | Abstract Class | Interface |
|---|---|---|
| Instantiate | No | No |
| Constructor | Yes | No |
| Instance fields | Yes | No (only constants) |
| Concrete methods | Yes | Default methods only |
| Multiple inheritance | No (single) | Yes (multiple) |
| IS-A relationship | Strong (e.g., Dog IS-A Animal) | Contract (e.g., Dog CAN bark) |
| Access modifiers | Any | `public` only |

**When to choose:**
- Use **abstract class** when classes share common state or behavior (strong IS-A relationship).
- Use **interface** when unrelated classes share a capability (CAN-DO relationship).

```java
// IS-A → abstract class
abstract class Animal { ... }
class Dog extends Animal { ... }

// CAN-DO → interface
interface Swimmable { void swim(); }
class Duck extends Animal implements Swimmable { ... }
class Fish extends Animal implements Swimmable { ... }
```

### 7.4 Functional Interfaces (Java 8+)

An interface with exactly one abstract method is a **functional interface**, usable with lambdas.

```java
@FunctionalInterface
interface Greeting {
    void greet(String name);
}

// Traditional
Greeting g1 = new Greeting() {
    public void greet(String name) { System.out.println("Hello, " + name); }
};

// Lambda
Greeting g2 = name -> System.out.println("Hello, " + name);
g2.greet("Balqis");
```

Common built-in functional interfaces: `Comparator<T>`, `Runnable`, `Callable<T>`, `Predicate<T>`, `Function<T,R>`.

---

## Topic 8 — Generics & Declaratives

### 8.1 Why Generics?

Without generics, you'd need separate classes for `IntBox`, `StringBox`, etc., or use `Object` (with unsafe casts).

```java
// Without generics — UNSAFE
List list = new ArrayList();
list.add("hello");
list.add(42);       // accidentally mixed
String s = (String) list.get(1);   // ClassCastException at runtime!

// With generics — TYPE SAFE
List<String> list = new ArrayList<>();
list.add("hello");
// list.add(42);    // compile-time error — caught early
String s = list.get(0);   // no cast needed
```

### 8.2 Generic Class

```java
public class Box<T> {         // T is a type parameter
    private T value;

    public Box(T value) { this.value = value; }
    public T getValue()  { return value; }
    public void setValue(T value) { this.value = value; }

    @Override
    public String toString() { return "Box[" + value + "]"; }
}

Box<String>  strBox = new Box<>("Hello");
Box<Integer> intBox = new Box<>(42);
Box<Double>  dblBox = new Box<>(3.14);
```

### 8.3 Generic Method

```java
public class Utils {
    public static <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static <T extends Comparable<T>> T findMax(T[] arr) {
        T max = arr[0];
        for (T item : arr) {
            if (item.compareTo(max) > 0) max = item;
        }
        return max;
    }
}

Integer[] nums = {3, 1, 4, 1, 5, 9};
System.out.println(Utils.findMax(nums));   // 9
```

### 8.4 Bounded Type Parameters

```java
// Upper bound — T must be Number or a subclass of Number
public <T extends Number> double sum(T[] arr) {
    double total = 0;
    for (T val : arr) total += val.doubleValue();
    return total;
}

// Multiple bounds
public <T extends Comparable<T> & Serializable> T process(T val) { ... }
```

### 8.5 Wildcards

```java
// ? — unknown type
List<?> unknown = new ArrayList<String>();

// ? extends T — upper bounded (read-only, safe to read as T)
public double sumList(List<? extends Number> list) {
    return list.stream().mapToDouble(Number::doubleValue).sum();
}

// ? super T — lower bounded (write-safe, insert T or subtypes)
public void addNumbers(List<? super Integer> list) {
    list.add(1);
    list.add(2);
}
```

**PECS rule:** Producer Extends, Consumer Super.

### 8.6 Generic Interface

```java
public interface Repository<T, ID> {
    void save(T entity);
    T findById(ID id);
    List<T> findAll();
    void delete(ID id);
}

public class StudentRepository implements Repository<Student, Integer> {
    private List<Student> students = new ArrayList<>();

    @Override public void save(Student s) { students.add(s); }
    @Override public Student findById(Integer id) {
        return students.stream().filter(s -> s.id == id).findFirst().orElse(null);
    }
    @Override public List<Student> findAll() { return students; }
    @Override public void delete(Integer id) { students.removeIf(s -> s.id == id); }
}
```

### 8.7 Collections Framework

```java
// List — ordered, duplicates allowed
List<String> list = new ArrayList<>();
list.add("A"); list.add("B"); list.add("A");
// [A, B, A]

// Set — unordered, NO duplicates
Set<String> set = new HashSet<>();
set.add("A"); set.add("B"); set.add("A");
// [A, B] — only unique values

// Map — key-value pairs
Map<String, Integer> map = new HashMap<>();
map.put("Alice", 90);
map.put("Bob", 85);
map.get("Alice");          // 90
map.containsKey("Bob");    // true

// Queue — FIFO
Queue<Integer> queue = new LinkedList<>();
queue.offer(1); queue.offer(2); queue.offer(3);
queue.poll();              // removes and returns 1

// Stack — LIFO
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1); stack.push(2);
stack.pop();               // removes and returns 2
```

### 8.8 Declarative Style — Streams & Lambdas

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Dave", "Eve");

// Imperative (traditional)
List<String> result = new ArrayList<>();
for (String name : names) {
    if (name.length() > 3) {
        result.add(name.toUpperCase());
    }
}
Collections.sort(result);

// Declarative (streams)
List<String> result = names.stream()
    .filter(name -> name.length() > 3)   // keep names longer than 3 chars
    .map(String::toUpperCase)             // transform to uppercase
    .sorted()                             // sort alphabetically
    .collect(Collectors.toList());        // collect into list
```

**Common stream operations:**

| Operation | Type | Description |
|---|---|---|
| `filter(Predicate)` | Intermediate | Keep elements matching condition |
| `map(Function)` | Intermediate | Transform each element |
| `sorted()` | Intermediate | Sort elements |
| `distinct()` | Intermediate | Remove duplicates |
| `limit(n)` | Intermediate | Take first n elements |
| `forEach(Consumer)` | Terminal | Perform action on each |
| `collect(Collector)` | Terminal | Accumulate into collection |
| `count()` | Terminal | Count elements |
| `reduce(...)` | Terminal | Fold elements into one value |
| `findFirst()` | Terminal | Return first element as Optional |
| `anyMatch(Predicate)` | Terminal | True if any element matches |

```java
// More stream examples
int[] grades = {85, 92, 78, 65, 90, 55};

// Average of passing grades
OptionalDouble avg = IntStream.of(grades)
    .filter(g -> g >= 60)
    .average();

// Group by pass/fail
Map<Boolean, List<Integer>> grouped = IntStream.of(grades)
    .boxed()
    .collect(Collectors.partitioningBy(g -> g >= 60));
// {true=[85,92,78,65,90], false=[55]}
```

### 8.9 Method References

```java
// Lambda vs method reference (equivalent)
list.forEach(s -> System.out.println(s));
list.forEach(System.out::println);           // static/instance method ref

list.stream().map(s -> s.toUpperCase());
list.stream().map(String::toUpperCase);      // instance method ref

list.stream().map(s -> new StringBuilder(s));
list.stream().map(StringBuilder::new);       // constructor ref
```

---

## Topic 9 — Crazy Eight Problem (Soal 5)

### 9.1 Problem Overview
Crazy Eights is a card game. This problem tests your mastery of ALL previous topics — OOP, generics, collections, inheritance, interfaces, and control flow — combined into one system.

### 9.2 Game Rules
1. A standard 52-card deck is used.
2. Each player is dealt 5 cards (or 7 for 2 players).
3. A card is placed face-up as the starter (discard pile).
4. Players take turns playing a card that matches the top card's **suit OR rank**.
5. **Eights are wild** — an Eight can be played on any card, and the player who plays it declares the new suit.
6. If a player cannot play, they draw from the deck.
7. First player to empty their hand wins.

### 9.3 Core Class Design

```java
// Enums for type safety
public enum Suit   { CLUBS, DIAMONDS, HEARTS, SPADES }
public enum Rank   { TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT,
                     NINE, TEN, JACK, QUEEN, KING, ACE }
```

```java
public class Card {
    private final Rank rank;
    private final Suit suit;

    public Card(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public Rank getRank() { return rank; }
    public Suit getSuit() { return suit; }

    public boolean isEight() { return rank == Rank.EIGHT; }

    // A card can be played if: same suit, same rank, or it's an Eight
    public boolean canPlayOn(Card topCard, Suit declaredSuit) {
        if (this.isEight()) return true;
        if (this.rank == topCard.getRank()) return true;
        Suit effectiveSuit = topCard.isEight() ? declaredSuit : topCard.getSuit();
        return this.suit == effectiveSuit;
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
```

```java
import java.util.*;

public class Deck {
    private final Deque<Card> cards = new ArrayDeque<>();

    public Deck() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(rank, suit));
            }
        }
        shuffle();
    }

    public void shuffle() {
        List<Card> list = new ArrayList<>(cards);
        Collections.shuffle(list);
        cards.clear();
        cards.addAll(list);
    }

    public Card draw() {
        if (cards.isEmpty()) throw new NoSuchElementException("Deck is empty");
        return cards.pop();
    }

    public boolean isEmpty()  { return cards.isEmpty(); }
    public int     remaining(){ return cards.size(); }
}
```

```java
public abstract class Player {
    protected String name;
    protected List<Card> hand = new ArrayList<>();

    public Player(String name) { this.name = name; }

    public void drawCard(Card c) { hand.add(c); }
    public boolean hasCards()    { return !hand.isEmpty(); }
    public List<Card> getHand()  { return hand; }
    public String getName()      { return name; }

    // Each player type decides HOW to play — polymorphism
    public abstract Card chooseCard(Card topCard, Suit declaredSuit);
    public abstract Suit chooseSuit();   // called when playing an Eight
}
```

```java
public class HumanPlayer extends Player {
    private final Scanner scanner = new Scanner(System.in);

    public HumanPlayer(String name) { super(name); }

    @Override
    public Card chooseCard(Card topCard, Suit declaredSuit) {
        System.out.println("\nYour hand:");
        for (int i = 0; i < hand.size(); i++) {
            System.out.printf("[%d] %s%n", i + 1, hand.get(i));
        }
        System.out.println("Top card: " + topCard +
            (topCard.isEight() ? " | Declared suit: " + declaredSuit : ""));
        System.out.println("Enter card number to play (0 to draw):");

        int choice = scanner.nextInt();
        if (choice == 0) return null;   // signal to draw

        Card selected = hand.get(choice - 1);
        if (!selected.canPlayOn(topCard, declaredSuit)) {
            System.out.println("Invalid card! Cannot play " + selected);
            return chooseCard(topCard, declaredSuit);   // recurse
        }
        hand.remove(choice - 1);
        return selected;
    }

    @Override
    public Suit chooseSuit() {
        System.out.println("Choose a suit (1=CLUBS 2=DIAMONDS 3=HEARTS 4=SPADES):");
        int choice = scanner.nextInt();
        return Suit.values()[choice - 1];
    }
}
```

```java
public class ComputerPlayer extends Player {
    public ComputerPlayer(String name) { super(name); }

    @Override
    public Card chooseCard(Card topCard, Suit declaredSuit) {
        // Play any valid non-Eight card first
        for (Card c : hand) {
            if (!c.isEight() && c.canPlayOn(topCard, declaredSuit)) {
                hand.remove(c);
                return c;
            }
        }
        // If only an Eight can be played, play it
        for (Card c : hand) {
            if (c.isEight()) {
                hand.remove(c);
                return c;
            }
        }
        return null;   // must draw
    }

    @Override
    public Suit chooseSuit() {
        // Pick the suit with most cards in hand
        Map<Suit, Long> freq = hand.stream()
            .collect(Collectors.groupingBy(Card::getSuit, Collectors.counting()));
        return freq.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse(Suit.HEARTS);
    }
}
```

```java
public class GameManager {
    private final Deck deck;
    private final List<Player> players;
    private final Deque<Card> discardPile = new ArrayDeque<>();
    private Suit declaredSuit;

    public GameManager(List<Player> players) {
        this.deck    = new Deck();
        this.players = players;
        dealCards(5);
        discardPile.push(deck.draw());
        declaredSuit = topCard().getSuit();
    }

    private void dealCards(int count) {
        for (int i = 0; i < count; i++) {
            for (Player p : players) {
                p.drawCard(deck.draw());
            }
        }
    }

    public Card topCard() { return discardPile.peek(); }

    public void play() {
        System.out.println("=== CRAZY EIGHTS ===");
        System.out.println("Starting card: " + topCard());

        int turnIndex = 0;
        while (true) {
            Player current = players.get(turnIndex % players.size());

            System.out.println("\n--- " + current.getName() + "'s turn ---");
            Card played = current.chooseCard(topCard(), declaredSuit);

            if (played == null) {
                // Player draws a card
                if (!deck.isEmpty()) {
                    Card drawn = deck.draw();
                    current.drawCard(drawn);
                    System.out.println(current.getName() + " draws: " + drawn);
                } else {
                    System.out.println("Deck empty — " + current.getName() + " skips.");
                }
            } else {
                discardPile.push(played);
                System.out.println(current.getName() + " plays: " + played);

                if (played.isEight()) {
                    declaredSuit = current.chooseSuit();
                    System.out.println(current.getName() + " declares: " + declaredSuit);
                } else {
                    declaredSuit = played.getSuit();
                }

                if (!current.hasCards()) {
                    System.out.println("\n🏆 " + current.getName() + " wins!");
                    return;
                }
            }
            turnIndex++;
        }
    }
}
```

```java
// Main entry point
public class CrazyEight {
    public static void main(String[] args) {
        List<Player> players = new ArrayList<>();
        players.add(new HumanPlayer("You"));
        players.add(new ComputerPlayer("CPU-1"));
        players.add(new ComputerPlayer("CPU-2"));

        GameManager game = new GameManager(players);
        game.play();
    }
}
```

### 9.4 OOP Concepts Used — Mapping

| Concept | Where Used |
|---|---|
| Encapsulation | `Card` (private fields), `Deck` (private deque) |
| Abstraction | `Player` (abstract class hiding per-player decision logic) |
| Inheritance | `HumanPlayer`, `ComputerPlayer` extend `Player` |
| Polymorphism | `chooseCard()` / `chooseSuit()` called via `Player` reference |
| Generics | `List<Card>`, `Deque<Card>`, `Map<Suit, Long>` |
| Streams | `chooseSuit()` in `ComputerPlayer` uses stream + groupingBy |
| Enum | `Suit`, `Rank` — type-safe constants |
| Exception handling | `NoSuchElementException` in `Deck.draw()` |
| Control flow | Game loop, switch on input, recursion for invalid input |
| Collections | `ArrayList`, `ArrayDeque`, `HashMap` |

### 9.5 Key Design Decisions to Understand

1. **Why `abstract Player`?** Because every player must choose cards, but HOW they choose differs. This forces every subclass to implement the contract.
2. **Why `Deque` for deck and discard pile?** A `Deque` is a double-ended queue — it efficiently supports stack operations (`push`/`pop`) for the discard pile and queue operations (`poll`) for the deck.
3. **Why enums for `Suit` and `Rank`?** Prevents invalid values (e.g., "Spade" vs "SPADES"), enables `switch` expressions, and makes comparisons safe.
4. **Why generics in `GameManager`?** `List<Player>` ensures only `Player` instances can be in the player list, while still working with both `HumanPlayer` and `ComputerPlayer` polymorphically.

---

## Quick Reference — Common Java Mistakes

| Mistake | Problem | Fix |
|---|---|---|
| `==` on Strings | Compares reference, not content | Use `.equals()` |
| Forgetting `break` in switch | Fall-through to next case | Add `break` |
| `nextInt()` then `nextLine()` | Leftover newline in buffer | Call `sc.nextLine()` after `nextInt()` |
| Modifying list while iterating | `ConcurrentModificationException` | Use `Iterator.remove()` or stream filter |
| Not closing resources | Memory/file handle leaks | Use try-with-resources |
| `arr.length()` on array | Arrays don't have `length()` | Use `arr.length` (no parentheses) |
| Downcasting without `instanceof` | `ClassCastException` | Check with `instanceof` first |
| Calling instance method from static | Compiler error | Pass object as parameter or make method static |

---

### 9.6 EXCEPTIONS
public static void printSize(String filename) throws FileNotFoundException { ... }

public static void main(String[] args) {
    printSize("myfile.txt");   // ← masalahnya di sini
}

Jawaban: TIDAK lulus kompilasi.
FileNotFoundException adalah checked exception (turunan IOException). Karena printSize mendeklarasikan throws FileNotFoundException, maka semua pemanggil wajib:

Menangkap dengan try-catch, atau
Mendeklarasikan throws FileNotFoundException juga

main tidak melakukan keduanya → compiler error.

Fix:
// Opsi 1: catch
public static void main(String[] args) {
    try {
        printSize("myfile.txt");
    } catch (FileNotFoundException e) {
        System.out.println("File tidak ditemukan: " + e.getMessage());
    }
}

// Opsi 2: propagate
public static void main(String[] args) throws FileNotFoundException {
    printSize("myfile.txt");
}

---
public static double circleArea(double radius) throws IllegalArgumentException { ... }

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    double radius = input.nextDouble();
    System.out.println(circleArea(radius));
}
Jawaban: LULUS kompilasi.
IllegalArgumentException adalah unchecked exception (turunan RuntimeException). Compiler tidak memaksa kamu menangkap atau mendeklarasikan ulang unchecked exceptions.

Pertanyaan lanjutan: Kalau deklarasi throws IllegalArgumentException dihilangkan, tetap lulus?
Ya, tetap lulus. Mendeklarasikan throws untuk unchecked exception itu opsional — boleh ada, boleh tidak. Tidak mengubah perilaku compiler.

Potensi exception di main:
        Baris       |           Exception           |       Jenis
input.nextDouble()  |   InputMismatchException      |   Unchecked
input.nextDouble()  |   NoSuchElementException      |   Unchecked
circleArea(radius)  |   IllegalArgumentException    |   Unchecked
                            (jika radius < 0)
Semua unchecked → compiler tidak complain meski tidak di-handle.

*End of Notes — Good luck!*