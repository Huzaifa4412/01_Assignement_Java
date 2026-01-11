# Assignment 01 - Practice Questions for Session 1

This assignment contains 8 Java programs covering basic mathematical calculations and conditional logic.

## Directory Structure

```
.
├── 01_practise/
│   └── Main.java
├── 02_practise/
│   └── Main.java
├── 03_practise/
│   └── Main.java
├── 04_practise/
│   └── Main.java
├── 05_practise/
│   └── Main.java
├── 06_practise/
│   └── Main.java
├── 07_practise/
│   └── Main.java
├── 08_practise/
│   └── Main.java
├── Resources/
│   └── docs.pdf
└── README.md
```

## Problems

### 01 - Percentage Marks
Calculates the percentage marks of high school graduates.

**Input:** Obtained marks, Maximum marks  
**Output:** Percentage with 2 decimal places

**Formula:** `percentage = (obtainedMarks / maximumMarks) * 100`

**Example:**
```
Enter the obtained marks: 450
Enter the maximum marks: 500
Percentage Marks: 90.00%
```

---

### 02 - Circle Circumference and Area
Calculates the circumference and area of a circle given its radius.

**Input:** Radius  
**Output:** Circumference, Area (both with 2 decimal places)

**Formula:** 
- `circumference = 2 * π * radius`
- `area = π * radius²`

**Example:**
```
Enter Radius of Circle: 5
Circumference of Circle: 31.42
Area of Circle: 78.54
```

---

### 03 - Discounted Selling Price
Calculates the discounted selling price from original price and discount percentage.

**Input:** Original selling price, Discount percentage  
**Output:** Discounted selling price

**Formula:** `discountedPrice = originalPrice - (originalPrice * discountPercentage / 100)`

**Example:**
```
Enter the original selling price: 100
Enter the discount percentage: 10
Discounted selling price: 90.0
```

---

### 04 - Original Selling Price
Calculates the original selling price from discounted price and discount percentage.

**Input:** Discounted selling price, Discount percentage  
**Output:** Original selling price

**Formula:** `originalPrice = discountedPrice / (1 - discountPercentage / 100)`

**Example:**
```
Enter the discounted selling price: 80
Enter the discount percentage: 20
Original selling price: 100.0
```

---

### 05 - Watts Calculator
Calculates the power consumption (Watts) from voltage and amperes.

**Input:** Voltage, Amperes  
**Output:** Watts

**Formula:** `watts = voltage * amperes`

**Example:**
```
Enter the voltage: 120
Enter the amperes: 5
Watts: 600.0
```

---

### 06 - Trapezoid Area
Calculates the area of a trapezoid given the lengths of two parallel sides and the height.

**Input:** First parallel side (a), Second parallel side (b), Height (h)  
**Output:** Area of trapezoid

**Formula:** `area = h * (a + b) / 2`

**Example:**
```
Enter the length of first parallel side: 10
Enter the length of second parallel side: 6
Enter the height: 5
Area of trapezoid: 40.0
```

---

### 07 - EVEN/ODD Checker
Determines whether a given integer is even or odd.

**Input:** Integer number  
**Output:** "EVEN" or "ODD"

**Logic:** If `number % 2 == 0` then EVEN, otherwise ODD

**Example:**
```
Enter an integer number: 7
ODD
```

---

### 08 - Triangle Area (Heron's Formula)
Calculates the area of a triangle using Heron's formula given the lengths of all three sides.

**Input:** First side (a), Second side (b), Third side (c)  
**Output:** Area of triangle

**Formula:** 
- `s = (a + b + c) / 2`
- `area = √(s(s-a)(s-b)(s-c))`

**Example:**
```
Enter the length of first side: 3
Enter the length of second side: 4
Enter the length of third side: 5
Area of triangle: 6.0
```

## How to Run

To compile and run any program:

```bash
# Compile
javac 01_practise/Main.java

# Run
cd 01_practise
java Main
```

Replace `01_practise` with the appropriate folder number.

## Requirements

- Java Development Kit (JDK) 8 or higher
- Any text editor or IDE

## Status

✅ Assignment 01 Completed
