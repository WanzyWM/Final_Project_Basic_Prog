# Simple Tic-Tac-Toe Game – Java Console + Database

## Student Information
Name      :  Ali Mahha
Student ID:  5999252001
Class     :  IUP
## GitHub Repository
_Link: https://github.com/WanzyWM/Final_Project_Basic_Prog/tree/main/tictactoe_console

---

## Project Description
This is a simple Tic-Tac-Toe game built in Java with a **console interface** (replacing Java Swing) and a **relational database** backend.  
The player logs in, plays against the computer, and their statistics (wins, losses, draws, score) are saved after each game.

---

## Features
- Login using database credentials
- Play Tic-Tac-Toe against the computer (console board)
- Smart computer AI (win > block > center > corner > random)
- Record wins, losses, draws, and score
- Display personal statistics
- Display Top 5 scorers from the database

---

## Score Rules
| Result | Score Change |
|--------|-------------|
| Win    | +10 points  |
| Draw   | +3 points   |
| Lose   | +0 points   |

---

## Database
Supported: **MySQL** / PostgreSQL / SQL Server (MySQL is the default).

### One-table schema (`players`)
| Column   | Type         | Description              |
|----------|--------------|--------------------------|
| id       | INT (PK)     | Auto-increment identifier|
| username | VARCHAR(50)  | Unique login name        |
| password | VARCHAR(100) | Plain-text password      |
| wins     | INT          | Number of wins           |
| losses   | INT          | Number of losses         |
| draws    | INT          | Number of draws          |
| score    | INT          | Total score              |

---

## How to Run

### 1. Create the database
```bash
mysql -u root -p < database/schema.sql
```
Or open your MySQL client and run the contents of `database/schema.sql` manually.

### 2. Configure the connection
Edit `src/DatabaseManager.java` and set your database **URL**, **USER**, and **PASSWORD**.

### 3. Add the JDBC driver
Download **mysql-connector-j-x.x.x.jar** from https://dev.mysql.com/downloads/connector/j/  
Place it in a `lib/` folder at the project root.

### 4. Compile
```bash
cd src
javac -cp .;../lib/mysql-connector-j-x.x.x.jar *.java      # Windows
javac -cp .:../lib/mysql-connector-j-x.x.x.jar *.java      # macOS / Linux
```

### 5. Run
```bash
java -cp .;../lib/mysql-connector-j-x.x.x.jar Main         # Windows
java -cp .:../lib/mysql-connector-j-x.x.x.jar Main         # macOS / Linux
```

Default test accounts (inserted by `schema.sql`):
| Username  | Password |
|-----------|----------|
| student1  | 12345    |
| student2  | 12345    |

---

## Class Explanation

| Class           | Responsibility |
|-----------------|----------------|
| `Main`          | Entry point; login loop, main menu loop, game session |
| `DatabaseManager` | Provides a JDBC `Connection` |
| `Player`        | Model: stores id, username, wins, losses, draws, score |
| `PlayerService` | DB operations: login, updateStatistics, refreshPlayer, getTopFiveScorers |
| `GameLogic`     | Board state, move validation, win/draw detection, computer AI |
| `ConsoleUI`     | All console input/output (replaces Swing frames) |

---
