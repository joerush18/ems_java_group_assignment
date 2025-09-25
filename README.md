# Employee Management System (EMS)

A comprehensive Java application demonstrating Object-Oriented Programming principles including inheritance, polymorphism, abstraction, and encapsulation.

## Project Overview

This Employee Management System allows company administrators to manage employees, their personal details, monthly performance, and salary information. The system demonstrates advanced Java concepts and provides a complete text-based user interface.

## Features

### Core Functionality

- **Employee Management**: Add, update, delete, and query employee information
- **Performance Tracking**: Record and manage employee performance ratings
- **Salary Management**: Handle salary calculations, bonuses, and fines
- **File Operations**: Read from and write to CSV files for data persistence
- **Exception Handling**: Comprehensive error handling with try-catch blocks
- **Text-based UI**: Interactive command-line interface

### Object-Oriented Programming Concepts

#### 1. Inheritance

- **Abstract Employee Class**: Base class with common properties and abstract methods
- **Concrete Subclasses**: Manager, Regular, and Intern classes extending Employee
- **Code Reusability**: Shared attributes and methods across employee types

#### 2. Polymorphism

- **Method Overriding**: Different salary calculation logic for each employee type
- **Runtime Polymorphism**: Treating different employee types uniformly
- **Dynamic Method Dispatch**: Appropriate method calls based on object type

#### 3. Abstraction

- **Abstract Methods**: `calculateSalary()` and `getEmployeeType()` must be implemented by subclasses
- **Interface Design**: Common interface for all employee types
- **Implementation Hiding**: Details hidden behind abstract methods

#### 4. Encapsulation

- **Private/Protected Attributes**: Data hiding with controlled access
- **Getter/Setter Methods**: Controlled access to object properties
- **Data Validation**: Input validation in setter methods

### Java Collections Usage

#### ArrayList

- **Purpose**: Store employee objects for efficient random access and iteration
- **Benefits**: Fast access by index, efficient iteration, dynamic sizing
- **Use Case**: Main employee storage and retrieval operations

#### LinkedList

- **Purpose**: Store performance and salary records for efficient insertion/deletion
- **Benefits**: Fast insertion/deletion, memory efficient for frequent modifications
- **Use Case**: Performance records and salary records management

#### Queue (LinkedList Implementation)

- **Purpose**: Process employee requests in FIFO (First In, First Out) order
- **Benefits**: Maintains order of requests, efficient enqueue/dequeue operations
- **Use Case**: Workflow management for warnings, appreciations, bonuses, and fines

### File Handling

#### CSV File Operations

- **Employee Data**: `data/employee_data.csv` - Main employee information
- **Performance Records**: `data/performance_records.csv` - Monthly performance data
- **Salary Records**: `data/salary_records.csv` - Monthly salary information

#### Exception Handling

- **File I/O Exceptions**: Proper handling of file not found, read/write errors
- **Data Validation**: Input validation with meaningful error messages
- **Graceful Degradation**: System continues operation even with file errors

## Project Structure

```
group_project/
├── src/main/java/com/ems/
│   ├── model/
│   │   ├── Employee.java          # Abstract base class
│   │   ├── Manager.java           # Manager subclass
│   │   ├── Regular.java           # Regular employee subclass
│   │   ├── Intern.java            # Intern subclass
│   │   ├── Performance.java       # Performance tracking
│   │   └── SalaryRecord.java      # Salary management
│   ├── service/
│   │   └── EmployeeManagementSystem.java  # Main business logic
│   ├── ui/
│   │   └── EMSUserInterface.java  # Text-based user interface
│   ├── util/
│   │   └── FileHandler.java       # File I/O operations
│   ├── test/
│   │   └── EMSTestSuite.java      # Comprehensive test suite
│   └── EMSApplication.java         # Main application entry point
├── data/
│   ├── employee_data.csv          # Sample employee data (20 records)
│   ├── performance_records.csv    # Sample performance data
│   └── salary_records.csv         # Sample salary data
├── UML_Diagram.txt               # Class diagram documentation
└── README.md                     # This file
```

## Sample Data

The system includes 20 sample employee records with diverse employee types:

- **Managers**: 6 records with team management responsibilities
- **Regular Employees**: 10 records with various experience levels
- **Interns**: 4 records with university affiliations and internship periods

## How to Run

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Command line terminal

### Compilation and Execution

1. **Compile the project:**

   ```bash
   cd /Users/sarojaryal/Desktop/koi/java/group_project
   javac -d . src/main/java/com/ems/*.java src/main/java/com/ems/*/*.java
   ```

2. **Run the main application:**

   ```bash
   java com.ems.EMSApplication
   ```

3. **Run the test suite:**
   ```bash
   java com.ems.test.EMSTestSuite
   ```

### Using the Application

1. **Start the application** - The main menu will be displayed
2. **Load records** - Choose option 1 to load existing employee data
3. **Add employees** - Choose option 2 to add new employees
4. **Update information** - Choose option 3 to modify employee details
5. **Delete employees** - Choose option 4 to remove employees
6. **Query data** - Choose option 5 to search and view employee information
7. **Exit** - Choose option 6 to save and exit

## Key Features Demonstrated

### 1. Polymorphic Salary Calculation

```java
// Different calculation logic for each employee type
Manager: Base Salary + Management Bonus + Performance Bonus
Regular: Base Salary + Experience Bonus + Performance Bonus
Intern: Stipend + Performance Adjustment
```

### 2. Collections Efficiency

- **ArrayList**: O(1) random access for employee lookups
- **LinkedList**: O(1) insertion/deletion for performance records
- **Queue**: FIFO processing of employee requests

### 3. Exception Handling

- File I/O exceptions with graceful fallbacks
- Input validation with meaningful error messages
- System continues operation despite individual failures

### 4. File Persistence

- Automatic backup creation before saving
- CSV format for easy data exchange
- Comprehensive data validation during file operations

## Testing

The `EMSTestSuite` class provides comprehensive testing including:

- Employee creation and inheritance
- Polymorphism verification
- Collections usage validation
- File operations testing
- Exception handling verification
- Edge case testing
- Performance and salary management
- Search operations validation

## Design Patterns Used

1. **Template Method Pattern**: Abstract Employee class defines common structure
2. **Strategy Pattern**: Different salary calculation strategies for each employee type
3. **Factory Pattern**: Employee creation based on type selection
4. **Observer Pattern**: Performance updates affecting salary calculations

## Future Enhancements

- Database integration for better data persistence
- Web-based user interface
- Advanced reporting and analytics
- Email notification system
- Role-based access control
- Audit trail functionality

## Group Project Requirements Met

✅ **Object-Oriented Programming Concepts**

- Inheritance: Employee hierarchy with Manager, Regular, Intern
- Polymorphism: Different salary calculations and behaviors
- Abstraction: Abstract Employee class with abstract methods
- Encapsulation: Private attributes with controlled access

✅ **Java Collections Usage**

- ArrayList for efficient employee storage and access
- LinkedList for performance and salary record management
- Queue for workflow management
- Stream operations for data processing

✅ **File Handling**

- CSV file reading and writing
- Exception handling for file operations
- Data validation and error recovery

✅ **Exception Handling**

- Try-catch blocks throughout the application
- Meaningful error messages
- Graceful error recovery

✅ **Text-based User Interface**

- Interactive menu system
- Clear prompts and feedback
- Intuitive navigation

✅ **System Functionality**

- Complete CRUD operations for employees
- Performance and salary management
- Search and query capabilities
- Data persistence

This project demonstrates a comprehensive understanding of Java programming concepts and provides a solid foundation for enterprise-level applications.
