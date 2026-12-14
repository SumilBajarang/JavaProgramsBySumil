JAVA NOTES - ARRAYS (BEGINNER FRIENDLY)
========================================

TABLE OF CONTENTS
-----------------
1. What Is an Array?
2. Data Type vs Data Structure
3. Important Features of an Array
4. Declaring and Creating an Array
5. Reference Variable vs Array Object
6. Array Size and Index
7. Default Values in an Array
8. Assigning and Reading Values
9. Where Is an Array Stored in Memory?
10. What Is Array Traversal?
11. Traversing an Array Using a Normal for Loop
12. Traversing an Array Using an Enhanced for Loop
13. The length Property
14. ArrayIndexOutOfBoundsException
15. Limitations of Arrays
16. Array vs ArrayList
17. Complete Example
18. Common Mistakes
19. Interview Questions
20. Quick Revision Summary


1. WHAT IS AN ARRAY?
--------------------
CONCEPT:
An array is a data structure used to store multiple values in one variable.

EXPLANATION:
- In Java, an array stores multiple values of the same data type.
- Each value is stored in an element of the array.
- Every element can be accessed using its index.
- An array has a fixed size. Its size cannot be changed after it is created.

EXAMPLE:
int[] marks = new int[5];

This creates an integer array that can store 5 integer values.

IMPORTANT:
An int array stores int values. A String array stores String references.
A normal Java array cannot directly mix unrelated element types such as int and String.


2. DATA TYPE VS DATA STRUCTURE
------------------------------
CONCEPT:
A data type and a data structure serve different purposes.

EXPLANATION:
- A data type defines what kind of value a variable can hold, such as int, char, boolean or double.
- A data structure organizes and stores data so that it can be accessed and managed.
- An array is a data structure.
- int, byte, short, long, float, double, char and boolean are Java's 8 primitive data types.

EXAMPLE:
int age = 28;

Here, int is the data type.

int[] ages = new int[5];

Here, int is the element type, and the array is the data structure.


3. IMPORTANT FEATURES OF AN ARRAY
---------------------------------
1. Arrays store elements of one declared element type.
2. Arrays have a fixed length.
3. Array indexes start from 0.
4. The last valid index is length - 1.
5. Array elements can be read or updated using an index.
6. A newly created array's elements receive default values.
7. In Java, an array is an object created on the heap.

EXAMPLE:
int[] numbers = new int[3];

The array has 3 elements, with valid indexes 0, 1 and 2.


4. DECLARING AND CREATING AN ARRAY
----------------------------------
CONCEPT:
An array variable must refer to an array object before it can be used to access elements.

SYNTAX:
int[] numbers = new int[5];

EXPLANATION:
- int[] means the variable refers to an array whose elements are int values.
- numbers is the reference variable.
- new creates a new array object.
- int[5] creates space for 5 int elements.
- The array length is 5.

Another valid declaration style is:
int numbers[] = new int[5];

The style int[] numbers is generally preferred because the array type is clear.

You can also create an array with initial values:
int[] numbers = {10, 20, 30, 40, 50};

In this case, Java determines the length from the number of values.


5. REFERENCE VARIABLE VS ARRAY OBJECT
-------------------------------------
CONCEPT:
The reference variable and the array object are not the same thing.

EXPLANATION:
In this statement:
int[] numbers = new int[5];

- numbers is a reference variable.
- new int[5] creates the array object.
- The reference variable holds a reference to that object.
- The array object contains the elements.

Think of the reference as a way to reach the array. The reference is not the array's elements themselves.

IMPORTANT:
Do not assume that a reference variable always lives in stack memory.
Its location depends on how and where it is declared. For example, a local reference variable is typically associated with a method's stack frame, while an instance field belongs to an object.
The array object itself is created on the heap.


6. ARRAY SIZE AND INDEX
-----------------------
CONCEPT:
An index identifies the position of an element in an array.

EXAMPLE:
int[] numbers = new int[5];

Index:    0    1    2    3    4
Element: [ ]  [ ]  [ ]  [ ]  [ ]

EXPLANATION:
- The first element is at index 0.
- The second element is at index 1.
- The third element is at index 2.
- The fourth element is at index 3.
- The fifth element is at index 4.

FORMULA:
If the array length is n, valid indexes range from 0 to n - 1.

For an array of length 5:
First index = 0
Last index = 5 - 1 = 4

IMPORTANT:
Array length and last index are different.
For example, length = 5, but the last index = 4.


7. DEFAULT VALUES IN AN ARRAY
-----------------------------
CONCEPT:
Java initializes array elements with default values when an array is created.

COMMON DEFAULT VALUES:
- int, byte, short, long: 0
- float: 0.0f
- double: 0.0d
- char: the null character '\u0000'
- boolean: false
- Reference types, including String: null

EXAMPLE:
int[] numbers = new int[5];

The values are initially:
[0, 0, 0, 0, 0]

EXAMPLE:
boolean[] flags = new boolean[3];

The values are initially:
[false, false, false]

IMPORTANT:
Local variables do not automatically receive these same usable defaults. The default values described here apply to the elements of a newly created array.


8. ASSIGNING AND READING VALUES
-------------------------------
CONCEPT:
Use the array reference and an index to update or read an element.

EXAMPLE:
int[] numbers = new int[5];

numbers[0] = 10;
numbers[1] = 40;

System.out.println(numbers[0]);
System.out.println(numbers[1]);

OUTPUT:
10
40

EXPLANATION:
- numbers[0] = 10 stores 10 at index 0.
- numbers[1] = 40 stores 40 at index 1.
- System.out.println(numbers[0]) reads and prints the value at index 0.

After these assignments, the array contains:
[10, 40, 0, 0, 0]


9. WHERE IS AN ARRAY STORED IN MEMORY?
--------------------------------------
CONCEPT:
A Java array is an object, and the array object is created on the heap.

EXAMPLE:
int[] numbers = new int[5];

EXPLANATION:
- new int[5] creates the array object on the heap.
- numbers refers to the array object.
- The elements are part of the array object.
- A local reference variable is typically stored in the method's stack frame, but a reference stored as an object field is part of that object.

INTERVIEW POINT:
The array object is on the heap. Do not say that every array reference must be on the stack; its location depends on how it is declared and used.


10. WHAT IS ARRAY TRAVERSAL?
----------------------------
CONCEPT:
Traversal means visiting array elements one by one.

EXAMPLE:
int[] numbers = {10, 20, 30, 40, 50};

To traverse this array, visit:
numbers[0], numbers[1], numbers[2], numbers[3], numbers[4]

Traversal is useful when you want to print, inspect, count or process every element.


11. TRAVERSING USING A NORMAL FOR LOOP
--------------------------------------
CONCEPT:
Use a normal for loop when you need the index or want control over which elements are visited.

EXAMPLE:
int[] numbers = {10, 20, 30, 40, 50};

for (int index = 0; index < numbers.length; index++) {
    System.out.println(numbers[index]);
}

OUTPUT:
10
20
30
40
50

EXPLANATION:
- int index = 0 starts at the first index.
- index < numbers.length keeps the loop running while the index is valid.
- index++ increases the index by 1 after each iteration.
- numbers[index] accesses the current element.

IMPORTANT:
Prefer index < numbers.length over hard-coding a last index such as 4.
If the array size changes, the loop still works correctly.


12. TRAVERSING USING AN ENHANCED FOR LOOP
-----------------------------------------
CONCEPT:
The enhanced for loop is also called the for-each loop.

SYNTAX:
for (elementType variable : array) {
    // use variable
}

EXAMPLE:
int[] numbers = {10, 20, 30, 40, 50};

for (int current : numbers) {
    System.out.println(current);
}

OUTPUT:
10
20
30
40
50

EXPLANATION:
- Java takes each element from numbers, one at a time.
- The current element is assigned to current.
- The loop stops after all elements have been visited.

WHEN TO USE IT:
Use a for-each loop when you only need to process each value and do not need the index.

LIMITATION:
A for-each loop does not directly provide the current index. Use a normal for loop if you need the index or need to update elements by index.


13. THE length PROPERTY
-----------------------
CONCEPT:
Use array.length to find the number of elements in an array.

EXAMPLE:
int[] numbers = {10, 20, 30, 40, 50};

System.out.println(numbers.length);

OUTPUT:
5

IMPORTANT:
- For arrays, length is a property, so write numbers.length.
- Do not write numbers.length().
- Strings use the method length(), for example text.length().
- ArrayList uses the method size(), for example list.size().

LAST VALID INDEX:
numbers.length - 1

For an array of length 5:
numbers.length - 1 = 4


14. ArrayIndexOutOfBoundsException
----------------------------------
CONCEPT:
Java throws ArrayIndexOutOfBoundsException when code tries to access an index outside the valid range.

EXAMPLE:
int[] numbers = new int[5];

System.out.println(numbers[5]);

RESULT:
This throws ArrayIndexOutOfBoundsException.

WHY?
The array has length 5, so its valid indexes are 0, 1, 2, 3 and 4.
Index 5 is not valid.

SAFE LOOP:
for (int index = 0; index < numbers.length; index++) {
    System.out.println(numbers[index]);
}

COMMON MISTAKE:
for (int index = 0; index <= numbers.length; index++)

This is incorrect for normal forward traversal because index eventually becomes equal to numbers.length, which is outside the array.

Correct condition:
index < numbers.length


15. LIMITATIONS OF ARRAYS
-------------------------
CONCEPT:
An array has a fixed length.

EXPLANATION:
After creating an array with a particular length, you cannot increase or decrease that same array object's length.

Example:
int[] contacts = new int[3000];

This array can hold 3000 int elements. If you try to store a value at contacts[3000], an ArrayIndexOutOfBoundsException occurs because the last valid index is 2999.

UNDERUTILIZATION:
Suppose an application creates space for 3000 contacts but a person uses only 10 slots.
The remaining slots still belong to that array. This can be an inefficient choice when the required number of elements varies greatly.

CAPACITY LIMIT:
If all 3000 slots are in use, the array cannot accept an additional element at index 3000.
You would need a different, larger array and copy the values, or use a resizable collection such as ArrayList.

IMPORTANT:
An array does not automatically crash just because all its elements contain values. The exception occurs when code accesses an invalid index.


16. ARRAY VS ARRAYLIST
----------------------
ARRAY:
- Has a fixed length after creation.
- Can store primitive values directly, such as int.
- Uses the length property.
- Example: int[] numbers = new int[5];

ARRAYLIST:
- Can grow or shrink as elements are added or removed.
- Stores objects, not primitive types directly. Wrapper classes such as Integer are used for integer values.
- Uses the size() method.
- Example: ArrayList<Integer> numbers = new ArrayList<>();

IMPORTANT:
ArrayList is useful when the number of elements may change. Arrays are useful when a fixed-size collection is suitable.


17. COMPLETE EXAMPLE
--------------------
Copy and paste this program into a file named ArrayTraversalDemo.java.

public class ArrayTraversalDemo {
    public static void main(String[] args) {

        int[] numbers = new int[5];

        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;

        System.out.println("Array length: " + numbers.length);

        System.out.println("Using a normal for loop:");
        for (int index = 0; index < numbers.length; index++) {
            System.out.println(numbers[index]);
        }

        System.out.println("Using a for-each loop:");
        for (int current : numbers) {
            System.out.println(current);
        }
    }
}

EXPECTED OUTPUT:
Array length: 5
Using a normal for loop:
10
20
30
40
50
Using a for-each loop:
10
20
30
40
50


18. COMMON MISTAKES
-------------------
1. Starting an array index at 1 instead of 0.
   Correct: The first index is 0.

2. Assuming an array of length 5 has a last index of 5.
   Correct: The last valid index is 4.

3. Using <= in a loop condition when traversing from 0 to the end.
   Incorrect: index <= numbers.length
   Correct: index < numbers.length

4. Writing numbers.length() for an array.
   Correct: numbers.length

5. Thinking the reference variable is the array object itself.
   Correct: The variable refers to the array object.

6. Thinking an array's length can be changed after creation.
   Correct: An array's length is fixed.

7. Assuming every array element starts as null.
   Correct: Default values depend on the element type. For example, int elements start at 0 and boolean elements start at false.

8. Using a for-each loop when the index is required.
   Correct: Use a normal for loop when you need the index.


19. INTERVIEW QUESTIONS
-----------------------
Q1. What is an array?
Answer: An array is a data structure that stores multiple elements of the same declared type and allows access through indexes.

Q2. What is the first index of a Java array?
Answer: 0.

Q3. What is the last valid index?
Answer: array.length - 1.

Q4. Can the length of an array be changed after creation?
Answer: No. The length of an array object is fixed.

Q5. Where is a Java array object created?
Answer: On the heap.

Q6. What does an array reference variable contain?
Answer: A reference to the array object.

Q7. What is the default value of an int array element?
Answer: 0.

Q8. What is the default value of a boolean array element?
Answer: false.

Q9. What happens if you access an invalid index?
Answer: Java throws ArrayIndexOutOfBoundsException.

Q10. How can you find the length of an array?
Answer: Use array.length.

Q11. What is array traversal?
Answer: Visiting array elements one by one.

Q12. What is the difference between a normal for loop and a for-each loop?
Answer: A normal for loop gives you direct control over the index. A for-each loop conveniently visits each element when the index is not needed.

Q13. What is the difference between an array and an ArrayList?
Answer: An array has a fixed length. An ArrayList can grow or shrink as elements are added or removed.


20. QUICK REVISION SUMMARY
--------------------------
- Array = a data structure for storing multiple elements of one declared type.
- Array length = fixed after creation.
- Indexing starts at 0.
- Last valid index = length - 1.
- int[] numbers = new int[5]; creates an array of 5 integers.
- numbers is the reference variable; new int[5] creates the array object.
- Array objects are created on the heap.
- Default int value = 0.
- Default boolean value = false.
- Default reference-type value = null.
- Traversal = visiting elements one by one.
- Normal for loop: best when the index is needed.
- For-each loop: convenient when only values are needed.
- Array length: numbers.length.
- Invalid index: ArrayIndexOutOfBoundsException.
- Use ArrayList when a resizable collection is needed.

END OF NOTES
