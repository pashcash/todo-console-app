# ✅ ToDo Console Application

## 📌 Description

A simple **console-based ToDo application** for task management.\
This project was built as a **pet project** to practice **Java Core**
and JSON handling with **Jackson**.

------------------------------------------------------------------------

## ⚙️ Features

-   ➕ Add a new task (title, description, due date)\
-   ❌ Delete a task\
-   ✅ Mark a task as completed\
-   📋 View all tasks\
-   🔍 Filter tasks:
    -   All
    -   Active
    -   Completed
-   💾 Save and load tasks from `data/tasks.json`

------------------------------------------------------------------------

## 🚀 How to Run

### 1. Clone the repository

``` bash
git clone https://github.com/YOUR_USERNAME/todo-console-app.git
cd todo-console-app
```

### 2. Run with Maven

Compile:

``` bash
mvn compile
```

Run:

``` bash
mvn exec:java -Dexec.mainClass="org.example.Main"
```

### 3. Run with Gradle

Build:

``` bash
gradle build
```

Run:

``` bash
gradle run
```

### 4. Run directly from console (without Maven/Gradle)

If you only have `javac` and `java` installed:

``` bash
# Go into the src folder
cd src/main/java

# Compile
javac -d ../../../out org/example/*.java

# Go to output folder
cd ../../../out

# Run
java org.example.Main
```

> Note: You need to add Jackson `.jar` files to your classpath if
> running without Maven/Gradle.\
> Download them from [Maven
> Central](https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-databind)
> and run with:

``` bash
java -cp ".:jackson-core.jar:jackson-databind.jar:jackson-annotations.jar:jackson-datatype-jsr310.jar" org.example.Main
```

------------------------------------------------------------------------

## 📌 Example `tasks.json`

``` json
{
  "ident1": {
    "title": "Do Java homework",
    "description": "Study collections and generics",
    "dueDate": "2025-09-25",
    "completed": false
  },
  "ident2": {
    "title": "Push project to GitHub",
    "description": "Create repository and README",
    "dueDate": "2025-09-26",
    "completed": true
  }
}
```

------------------------------------------------------------------------