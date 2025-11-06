# 🔢 Subtract Linked Lists (Java)

This project solves the **Subtract Linked Lists** problem —  
where two positive integers are represented as linked lists, and we must subtract the smaller one from the larger one.

---

## 🚀 Problem Description

You are given two linked lists, **L1** and **L2**.  
Each list represents a non-negative integer in forward order (most significant digit at the head).

Your task is to **subtract the smaller number from the larger one** and return the result as a linked list.

If both numbers are equal, return a single node with value **0**.  
The output list should not contain leading zeroes.

---

## 🧠 Example

### Input:
3
4 2 0
2
6 9



### Output:
3 5 1



**Explanation:**  
L1 = 420  
L2 = 69  
420 - 69 = 351 → Output = 3 → 5 → 1

---

## 🧩 Example 2

### Input:
1
4
1
6



### Output:
2


**Explanation:**  
6 - 4 = 2 → Output = 2

---

## ⚙️ Features

✅ Removes leading zeros from both lists  
✅ Handles borrow during subtraction  
✅ Works even when L2 > L1  
✅ Returns 0 when both lists are equal  

---

## 💻 Code Structure

Subtract-LinkedLists-Java/
├── Main.java # Contains the driver code
└── Solution.java # Contains the subtract logic


---

## 🧩 How It Works

1. **Remove leading zeroes** from both lists.  
2. **Compare** which number is greater.  
3. **Reverse** both lists to perform subtraction from the least significant digit.  
4. **Subtract digits** one by one with proper borrow handling.  
5. **Reverse back** the result and remove leading zeroes.  

---

## 🛠️ Technologies Used

- Java (JDK 8+)
- IntelliJ IDEA (recommended IDE)

---

## ▶️ How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/<your-username>/Subtract-LinkedLists-Java.git
Open in IntelliJ IDEA or VS Code.

Run the Main.java file.

Provide input as per the format in the console.

📜 Author
Ritesh Gawai
💻 Java Developer | 🎯 Problem Solver
