# TaskForge — Personal Task & Habit Tracker

Week 1 milestone of my remote Java / Spring Boot internship at SkillMe.

A Java console program that lets you add, list and complete tasks in memory.
Built to practise classes and objects, `ArrayList`, control flow with
if/else and loops, and reading user input with `Scanner`.

## Features

- Add a task with a title, priority (High / Medium / Low) and an optional due date
- List all tasks — incomplete tasks first, completed ones marked `[DONE]`
- Complete a task by its id, with clear messages if the id does not exist
  or the task is already completed
- List tasks that are due today or overdue (stretch goal)
- Input validation: invalid menu choices and non-numeric ids do not crash the program

## Project structure

```
src/
  Task.java      - a single task: id, title, priority, completed, dueDate
  TaskList.java  - holds tasks in an ArrayList; add / complete / list operations
  Main.java      - menu loop and user input handling
```

## How to compile and run

You need JDK 17 or newer.

```bash
javac -d out src/*.java
java -cp out Main
```

## Example session

```
=====================================
  TaskForge - Personal Task Tracker
=====================================
1) Add task
2) List tasks
3) Complete task
4) List tasks due today or overdue
5) Exit
Choose an option: 1
Task title: Finish Java Week 1 task
Priority (High / Medium / Low): High
Due date (yyyy-MM-dd, or press Enter to skip): 2026-12-13
Added: [ ]    #1  Finish Java Week 1 task  [High]  (due: 2026-12-13)
```

## Author

Md. Billal Hossain — SkillMe Java / Spring Boot Intern
