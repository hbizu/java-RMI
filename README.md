# Automated Exam Grading System 📚

## Project Description
Developed as part of the **Parallel and Distributed Programming** course, this project is a distributed application implemented using **Java RMI (Remote Method Invocation)** for the automated grading of mock exams. 

The application enables multiple clients to communicate with a centralized server responsible for processing exam answers. The exam consists of five multiple-choice questions (A, B, C, D, or E). Data persistence is managed by a **MySQL** database, which stores the answer keys and user submissions. The graphical user interface (GUI), built with **Java Swing**, ensures seamless user interaction.

## Core Features

### 💻 Client
* **GUI Interface:** Allows users to input their name and select answers for the five questions.
* **File Generation:** Automatically generates a text file (`.txt`) containing the answers in the format `<question_number>-<answer>` (e.g., `1-A`).
* **Server Communication:** Sends the file to the server via RMI and displays the returned final grade.

### ⚙️ Server
* **Validation:** Receives and validates the text files sent by clients.
* **Grading Logic:** Queries the MySQL database for the correct answer key to compare responses.
* **Scoring:** Calculates the final grade (1 point per correct answer; 0 points for incorrect or unanswered questions).
* **Data Logging:** Stores user responses and final grades back into the database.

## Database Schema (MySQL)

### Table: `gabarito` (Answer Key)
| Field | Type | Description |
| :--- | :--- | :--- |
| `id_da_questao` | int (PK) | Question identifier |
| `resposta_correta` | varchar(1) | The correct answer (A, B, C, D, or E) |

### Table: `respostas_dos_usuarios` (User Responses)
| Field | Type | Description |
| :--- | :--- | :--- |
| `id` | int (PK, AI) | Unique record identifier |
| `nome_do_usuario` | varchar(50) | User's name |
| `resposta_q1` to `resposta_q5` | varchar(1) | Individual question responses |
| `nota_final` | int | The calculated final grade |

## Technologies Used
* **Java** (RMI & Swing)
* **MySQL** (Database)
* **JDBC** (Database Connection)
