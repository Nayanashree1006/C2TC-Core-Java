# C2TC-Core-Java

This project is a **Core Java assignment** demonstrating the use of:
- Packages and subpackages  
- Access modifiers  
- Inheritance and class relationships  
- Utility classes and object-oriented concepts

---

## 🧩 Project Structure

C2TC-Core-Java/
│
├── src/
│ └── com/nayanashree/assignment/
│ ├── employees/
│ │ ├── Employee.java
│ │ ├── Manager.java
│ │ └── Developer.java
│ │
│ ├── utilities/
│ │ └── EmployeeUtilities.java
│ │
│ └── AssignmentMain.java
│
└── README.md
---

## 🚀 How It Works

1. **Employee.java** — base class containing common fields and methods for all employees.  
2. **Manager.java** — subclass representing a manager with department details.  
3. **Developer.java** — subclass representing a developer with a programming language.  
4. **EmployeeUtilities.java** — utility class for displaying details and increasing salaries.  
5. **AssignmentMain.java** — main class to run the program and demonstrate functionalities.

---

## 💡 Example Output

Employee Details:
Name: Alice
ID: 101
Salary: 85000
Department: Finance

Employee Details:
Name: Bob
ID: 102
Salary: 70000
Programming Language: Java

Increasing Alice's salary by 10%...
Increasing Bob's salary by 15%...

---

## ⚙️ How to Compile and Run

1. Open the terminal inside VS Code.  
2. Navigate to the project root folder (where `src` is located).  
3. Run the following commands:

```bash
Get-ChildItem -Path .\src -Recurse -Filter *.java | ForEach-Object FullName | javac -d out @()
java -cp out com.nayanashree.assignment.AssignmentMain

# For Linux/macOS
javac -d out $(find src -name "*.java")
java -cp out com.nayanashree.assignment.AssignmentMain

# For Windows PowerShell
# Replace @sources.txt with $(Get-Content sources.txt) to avoid the '@' variable error

🧑‍💻 Author

Nayana N
Core Java Assignment for C2TC Program
GitHub: Nayanashree1006
