# JAVA NOTES: STRING, STRING CONSTANT POOL, IMMUTABILITY AND STRINGBUILDER

## Table of Contents

1. Introduction to String
2. Creating Strings in Java
3. String Constant Pool (SCP)
4. How Multiple References Share a String
5. String Immutability
6. What Happens When We Modify a String?
7. Why Is String Immutable?
8. String vs StringBuilder
9. StringBuilder Methods and Examples
10. Stack Memory, Heap Memory and String Constant Pool
11. Important Interview Questions
12. Key Takeaways and Final Revision

---

## 1. Introduction to String

### Concept

A `String` is a sequence of characters used to represent text in Java.

### What is String?

- `String` is a predefined Java class.
- It belongs to the `java.lang` package.
- It is used to store text such as names, addresses and messages.
- A String is an object, not a primitive data type.
- String objects are immutable, which means their contents cannot be changed after creation.

### Example

```java
String name = "Jatin";

System.out.println(name);
```

Output:

```text
Jatin
```

### Understand the code

- `String` is the class (the type of object we want to refer to).
- `name` is a reference variable (a variable that refers to an object).
- `"Jatin"` is a string literal (text written inside double quotation marks).
- The reference variable `name` refers to a String object.

### String vs primitive data types

| Term    | Meaning                                              |
|---------|------------------------------------------------------|
| int     | Primitive data type used for whole numbers           |
| char    | Primitive data type used for a single character      |
| boolean | Primitive data type used for true or false           |
| String  | Class used to represent a sequence of characters     |

Remember:
A String is an object. It is not a primitive data type like `int`, `char` or `boolean`.

---

## 2. Creating Strings in Java

### Concept

There are two common ways to create String objects in Java:

1. Using a String literal.
2. Using the `new` keyword.

### 2.1 Creating a String using a literal

A string literal is text written inside double quotation marks.

Example:

```java
String name1 = "Jatin";
String name2 = "Jatin";

System.out.println(name1 == name2);
```

Output:

```text
true
```

Explanation:

- Java maintains a String Constant Pool.
- When the same literal is used again, Java can reuse the existing pooled String object.
- Therefore, `name1` and `name2` can refer to the same object.
- `==` checks whether both references point to the same object.

### 2.2 Creating a String using `new`

The `new` keyword explicitly creates a new object.

Example:

```java
String name1 = new String("Jatin");
String name2 = new String("Jatin");

System.out.println(name1 == name2);
System.out.println(name1.equals(name2));
```

Output:

```text
false
true
```

Explanation:

- Each `new String()` explicitly creates a distinct String object.
- `==` compares object references.
- `equals()` compares the text stored in the Strings.

### Comparison: String literal vs `new String()`

| Point | String literal | `new String()` |
|---|---|---|
| Example | `String s = "Java";` | `String s = new String("Java");` |
| Object reuse | Can reuse an equivalent pooled literal | Explicitly creates a distinct String object |
| Typical use | Recommended for ordinary String creation | Used only when there is a specific reason |

Remember:
Use string literals for ordinary String creation unless you have a specific reason to use `new String()`.

---

## 3. String Constant Pool (SCP)

### Concept

The String Constant Pool is a special area of the Java heap that supports reuse of interned String objects.

### What does the pool do?

When Java encounters a String literal, it can check whether an equivalent pooled String is already available.

- If an equivalent pooled String is available, Java can reuse it.
- Otherwise, Java can place a pooled String object there.
- This helps avoid unnecessary duplicate String objects when the same literal is reused.

### Example

```java
String name1 = "Jatin";
String name2 = "Jatin";
String name3 = "Jatin";
```

Conceptual memory representation:

```text
             STRING CONSTANT POOL

                 +-----------+
                 |  "Jatin"  |
                 +-----------+
                  ^    ^    ^
                  |    |    |
                name1 name2 name3
```

Explanation:

- Three reference variables are created.
- The same literal can be represented by one shared pooled String object.
- All three variables can refer to that same object.

### Benefits of the String Constant Pool

1. Reduces unnecessary duplicate String objects.
2. Improves memory efficiency when identical literals are reused.
3. Allows multiple reference variables to share the same String object.

### Important points

- In modern Java versions, the String Constant Pool is located in the heap.
- Not every String object belongs to the pool.
- A String created using `new String()` is a distinct object from the corresponding pooled literal.
- Runtime concatenation results are not automatically interned.

Remember:
The String Constant Pool helps Java reuse equivalent interned Strings. It is located in the heap in modern Java versions.

---

## 4. How Multiple References Share a String

### Concept

Multiple reference variables can refer to the same String object.

A reference variable is a variable that stores a reference to an object. The variables are separate, but the object they refer to can be shared.

### Example

```java
String x = "Java";
String y = "Java";
String z = "Java";

System.out.println(x == y);
System.out.println(y == z);
System.out.println(x == z);
```

Output:

```text
true
true
true
```

Explanation:

All three variables refer to the same pooled String object.

Conceptual representation:

```text
x --------\
           \
y -----------> "Java"
           /
z --------/
```

### Why is this useful?

Suppose an application uses the same text in many places.

Instead of creating a separate object for every identical literal, Java can reuse the pooled object. This can reduce memory usage.

Remember:
The reference variables are separate, but they can point to the same String object.

---

## 5. String Immutability

### Concept

Immutability means that an object's contents cannot be changed after the object has been created.

### What does immutable mean for String?

String objects are immutable in Java.

- Once a String object is created, its character contents cannot be modified.
- A reference variable can still be reassigned to refer to another String object.
- Changing a reference is different from changing the object.

### Example

```java
String name = "Jatin";

name = "Rahul";

System.out.println(name);
```

Output:

```text
Rahul
```

### What happened?

Initially:

```text
name -----> "Jatin"
```

After reassignment:

```text
name -----> "Rahul"
```

The original String object `"Jatin"` was not modified. The variable `name` was reassigned so that it now refers to `"Rahul"`.

### Important difference

| Action | Is it possible? | Explanation |
|---|---|---|
| Modify the contents of an existing String object | No | String is immutable |
| Reassign a String reference variable | Yes | The variable can refer to another String object |

Remember:
String immutability means the String object's contents cannot be changed. It does not mean that a reference variable cannot be reassigned.

---

## 6. What Happens When We Modify a String?

### Concept

String operations that produce different text return a String representing the result. They do not modify the original String object.

### 6.1 Example: Concatenation

Concatenation means joining text together.

```java
String x = "A";

x = x + "1";

System.out.println(x);
```

Output:

```text
A1
```

Explanation:

1. Initially, `x` refers to `"A"`.
2. The expression `x + "1"` produces the result `"A1"`.
3. The reference variable `x` is reassigned to refer to the result.
4. The original String object `"A"` remains unchanged.

Conceptually:

```text
Before:
x -----> "A"

After:
x -----> "A1"
```

### 6.2 Example: Repeated concatenation

```java
String x = "A";

x = x + "1";
x = x + "2";

System.out.println(x);
```

Output:

```text
A12
```

Explanation:

```text
Initially:                  "A"
After first concatenation:  "A1"
After second concatenation: "A12"
```

Each operation produces a result. The existing String objects are not modified.

Important point:
The result of runtime concatenation is not automatically stored in the String Constant Pool.

### 6.3 Example: `toUpperCase()`

`toUpperCase()` is a String method that returns a String with uppercase characters.

```java
String name = "jatin";

String upperName = name.toUpperCase();

System.out.println(name);
System.out.println(upperName);
```

Output:

```text
jatin
JATIN
```

Explanation:

- `name` still refers to `"jatin"`.
- `upperName` refers to the uppercase result.
- The original String remains unchanged.

Remember:
String methods that produce changed text return a result. To keep that result, store it in a variable or use it directly.

---

## 7. Why Is String Immutable?

### Concept

String immutability provides several benefits in Java.

### 7.1 Memory optimization

The String Constant Pool can reuse identical String objects. Because Strings are immutable, one reference cannot change the shared object's contents and unexpectedly affect other references.

### 7.2 Security

Strings are commonly used for file paths, URLs, class names and other values where unexpected modification could cause problems.

### 7.3 Safe sharing

Multiple variables can refer to the same String object because its contents cannot be changed.

### 7.4 Predictable behaviour

Once a String is created, its contents remain stable.

### 7.5 Reliable use in collections

String immutability helps make Strings reliable keys in hash-based collections such as `HashMap`.

A collection is an object used to store and manage multiple values. A `HashMap` stores key-value pairs.

Important interview point:
Do not say that memory optimization is the only reason Strings are immutable. Immutability also supports security, safe sharing and predictable behaviour.

Remember:
String immutability helps with memory reuse, security, safe sharing and predictable behaviour.

---

## 8. String vs StringBuilder

### Concept

`String` and `StringBuilder` are Java classes used to work with text. Their main difference is mutability.

### What is mutable?

Mutable means that an object's existing contents can be modified.

- String is immutable.
- StringBuilder is mutable.

### Comparison table

| Feature | String | StringBuilder |
|---|---|---|
| Mutability | Immutable | Mutable |
| Modifying contents | Produces a result; original stays unchanged | Can modify its existing character sequence |
| Repeated appending | May create intermediate String results | Usually more efficient for repeated modifications |
| Thread safety | Immutable contents are safe to share | Not synchronized |
| Common use | Ordinary text values | Building or modifying text repeatedly |
| Example | `text = text + "A";` | `builder.append("A");` |

### 8.1 Example: String

```java
String text = "A";

text = text + "1";
text = text + "2";

System.out.println(text);
```

Output:

```text
A12
```

Explanation:

Each concatenation produces a String result. The reference variable is reassigned to the latest result. The original String objects are not modified.

### 8.2 Example: StringBuilder

```java
StringBuilder builder = new StringBuilder("A");

builder.append("1");
builder.append("2");

System.out.println(builder);
```

Output:

```text
A12
```

Explanation:

- `StringBuilder` is mutable.
- `append()` adds text to its existing character sequence.
- The same StringBuilder object can be modified repeatedly.

### When should you use each?

- Use `String` for ordinary text values.
- Use `StringBuilder` when you need to make repeated changes to text.
- StringBuilder is generally preferable for many successive text modifications. It is not necessarily faster for every single operation.

Remember:
String = immutable. StringBuilder = mutable.

---

## 9. StringBuilder Methods and Examples

### Concept

`StringBuilder` is a Java class that provides methods to modify a character sequence.

A method is a block of code that performs an action. The following are commonly used StringBuilder methods.

### 9.1 `append()`

Purpose:
Adds text to the end of the existing character sequence.

Example:

```java
StringBuilder builder = new StringBuilder("Java");

builder.append(" Programming");

System.out.println(builder);
```

Output:

```text
Java Programming
```

### 9.2 `insert()`

Purpose:
Inserts text at a specified position.

Example:

```java
StringBuilder builder = new StringBuilder("Java");

builder.insert(0, "Learn ");

System.out.println(builder);
```

Output:

```text
Learn Java
```

Explanation:
Index `0` is the beginning of the character sequence.

### 9.3 `reverse()`

Purpose:
Reverses the character sequence.

Example:

```java
StringBuilder builder = new StringBuilder("Java");

builder.reverse();

System.out.println(builder);
```

Output:

```text
avaJ
```

### 9.4 `delete()`

Purpose:
Removes characters within a specified range.

Example:

```java
StringBuilder builder = new StringBuilder("Java Programming");

builder.delete(4, 16);

System.out.println(builder);
```

Output:

```text
Java
```

Explanation:
The start index is inclusive, and the end index is exclusive. This means the character at the start index is removed, but the character at the end index is not included in the deletion.

### 9.5 `replace()`

Purpose:
Replaces characters within a specified range with the supplied text.

Example:

```java
StringBuilder builder = new StringBuilder("Java");

builder.replace(0, 4, "Python");

System.out.println(builder);
```

Output:

```text
Python
```

### 9.6 `toString()`

Purpose:
Returns a String containing the current contents of the StringBuilder.

Example:

```java
StringBuilder builder = new StringBuilder("Java");

String text = builder.toString();

System.out.println(text);
```

Output:

```text
Java
```

### StringBuilder methods summary

| Method | Purpose |
|---|---|
| `append()` | Adds text at the end |
| `insert()` | Inserts text at a position |
| `delete()` | Removes characters in a range |
| `replace()` | Replaces characters in a range |
| `reverse()` | Reverses the character sequence |
| `toString()` | Returns a String containing the current contents |

Remember:
`append()` adds, `insert()` inserts, `delete()` removes, `replace()` replaces, `reverse()` reverses and `toString()` returns a String.

---

## 10. Stack Memory, Heap Memory and String Constant Pool

### Concept

Stack and heap are JVM runtime memory areas. The String Constant Pool is located in the heap in modern Java versions.

JVM stands for Java Virtual Machine. It is the environment that runs Java bytecode.

### 10.1 Stack memory

- Holds method frames.
- Stores local variables and local reference values conceptually.
- Each method invocation has its own stack frame.

A stack frame is the memory area associated with one method call.

### 10.2 Heap memory

- Stores objects and arrays.
- String objects and StringBuilder objects are allocated on the heap.

### 10.3 String Constant Pool

- Supports reuse of interned Strings.
- Is located in the heap in modern Java versions.
- Is not a separate memory area outside the heap.

### Example

```java
public class StringDemo {

    public static void main(String[] args) {

        String name = "Jatin";

        StringBuilder builder =
                new StringBuilder("Java");
    }
}
```

Conceptual representation:

```text
STACK                         HEAP
-------------------           -------------------------
name    --------------------> String object "Jatin"
                              (pooled literal)

builder --------------------> StringBuilder object
                              |
                              +-- character sequence
                                  "Java"
```

Explanation:

- `name` is a local reference variable.
- `builder` is a local reference variable.
- The StringBuilder object is on the heap.
- The literal `"Jatin"` can refer to a pooled String object.
- The literal `"Java"` used to initialise the StringBuilder can also refer to a pooled String object.
- The StringBuilder object itself is not stored in the String Constant Pool.

### Important corrections to remember

1. The String Constant Pool is not a separate memory area outside the heap.
2. A reference variable and the object it refers to are different things.
3. Static fields should not be treated as a simple fourth memory area alongside stack and heap.

Remember:
Local reference variables and the objects they refer to are different things. The String Constant Pool is part of the heap in modern Java versions.

---

## 11. Important Interview Questions

### Q1. What is String in Java?

Answer:
String is a class in the `java.lang` package used to represent a sequence of characters.

### Q2. What is the String Constant Pool?

Answer:
It is a mechanism that allows Java to reuse interned String objects, including string literals.

### Q3. Why does this return `true`?

```java
String a = "Java";
String b = "Java";

System.out.println(a == b);
```

Answer:
Both references point to the same pooled literal object.

### Q4. Why does this return `false`?

```java
String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);
```

Answer:
Each `new String()` explicitly creates a distinct String object.

### Q5. What is the difference between `==` and `equals()`?

Answer:

- `==` compares object references.
- `equals()` compares String contents.

### Q6. Can we modify a String after creation?

Answer:
No. String objects are immutable. Operations that produce different text return a result without changing the original object's contents.

### Q7. What happens when we write `x = x + "1"`?

Answer:
Java produces a concatenated String result and reassigns the reference variable `x` to that result.

### Q8. Why is String immutable?

Answer:
Immutability supports safe sharing, security, predictable behaviour and String Constant Pool optimisation.

### Q9. What is the difference between String and StringBuilder?

Answer:
String is immutable, whereas StringBuilder is mutable. StringBuilder is useful for repeated text modifications.

### Q10. Is StringBuilder thread-safe?

Answer:
No. StringBuilder is not synchronized. StringBuffer provides synchronized methods for use cases requiring synchronized access.

### Q11. Does every String object belong to the String Constant Pool?

Answer:
No. String literals and explicitly interned Strings can use the pool. Other String objects can exist outside it.

### Q12. Does concatenation always create a new String object?

Answer:
Concatenation produces a String result, but the JVM may optimise the operation or reuse an existing object in some circumstances. Do not assume that every concatenation necessarily allocates a distinct object.

---

## 12. Key Takeaways and Final Revision

### Key takeaways

1. String is a class in Java.
2. A string literal is text written inside double quotation marks.
3. Identical string literals can share the same pooled String object.
4. String objects are immutable.
5. Reference variables can be reassigned.
6. Reassigning a reference does not modify the original object.
7. Runtime concatenation results are not automatically interned.
8. `==` compares object references.
9. `equals()` compares String contents.
10. StringBuilder is mutable.
11. `append()` is commonly used to build text efficiently.
12. The String Constant Pool is located in the heap in modern Java.
13. Local reference variables and the objects they reference are different things.
14. String is suitable for ordinary text values; StringBuilder is generally useful for repeated text modifications.

### Final interview revision

```text
String                 = Immutable
StringBuilder          = Mutable
String literal         = Text written inside double quotation marks
String Constant Pool   = Reuse of interned String objects
==                     = Reference comparison
equals()               = Content comparison
append()               = Adds text to a StringBuilder
```

### Most important concept

String immutability concerns the String object itself.

Reassignment concerns the reference variable.

These are two different things.

### Suggested revision order

1. Understand String objects and reference variables.
2. Practise String literal creation and `new String()`.
3. Understand the String Constant Pool.
4. Practise `==` versus `equals()`.
5. Understand immutability and reassignment.
6. Compare String with StringBuilder.
7. Practise all six StringBuilder methods.
8. Revise stack, heap and the String Constant Pool.
9. Answer the interview questions without looking at the notes.
