# ☕ Java Learning Journey

Welcome! This repository is a hands-on guide to learning Java, one small program at a time. It pairs runnable examples with study notes, so you can read about a concept and then try it yourself.

## 📖 Introduction

**What you’ll find here:**

- More than 100 Java files, grouped by topic
- Study notes, interview Q&A, mind maps and visual summaries (PDF and PNG)
- Practice problems written as comments at the top of many programs

**Who it’s for:**

- **Beginners** who want a clear order to follow
- **Intermediate learners** who want to revise the fundamentals
- **Contributors** who want to add or improve material

**Topics covered so far:** operators, data types, user input, methods, an introduction to object-oriented programming (OOP), selection statements, loops and jump statements.

## 🚀 Getting Started

### 1. Install the tools

- **JDK (Java Development Kit) 11 or newer.** This lets you compile and run Java. [Eclipse Temurin](https://adoptium.net/) is a free option.
- **Git**, to download the repository. [Get Git](https://git-scm.com/downloads).
- **An editor** (optional), such as IntelliJ IDEA, Eclipse or VS Code.

Check that Java is ready:

```bash
java -version
javac -version
```

### 2. Download the repository

```bash
git clone https://github.com/SandeepB-2710/Java-Learning-Journey.git
cd Java-Learning-Journey
```

New to Git? On the GitHub page, select **Code → Download ZIP**, then unzip the folder.

### 3. Run your first program

The quickest way is to run a single file directly:

```bash
java Programs/basics/_01_Operators/_01_ArithmeticOperators.java
```

You can also compile first and then run:

```bash
cd Programs
javac -d ../out basics/_01_Operators/_01_ArithmeticOperators.java
java -cp ../out basics._01_Operators._01_ArithmeticOperators
```

- `javac` turns your code into a form Java can run.
- `-d ../out` puts the compiled files in a separate `out` folder.
- The last command uses dots instead of slashes, matching the `package` line in the file.

**Using an editor?** Open the project and mark `Programs` as the source folder. Then run any file that has a `main` method.

## 🗺️ Suggested Learning Path

We recommend this order, but feel free to jump to what you need.

| Step | Topic | Code folder (inside `Programs/`) |
|------|-------|-------------|
| 1 | Operators | `basics/_01_Operators` |
| 2 | Data types and type casting | `basics/_02_Datatypes` |
| 3 | Taking user input | `basics/_03_TakingUserInput` |
| 4 | Methods | `basics/_04_Methods` |
| 5 | Intro to OOP | `basics/_05_ObjectOrientation` |
| 6 | `if` and `switch` | `programmingEssentials/_01_ControlConstructs` |
| 7 | Loops | `programmingEssentials/_02_LoopingConstructs` |
| 8 | `break` and `continue` | `programmingEssentials/_03_JumpStatements` |

Pattern programs (`_04_PatternPrograms`) are just getting started.

## 💡 How to Practise

Try this routine for each topic:

1. **Read** the matching notes.
2. **Predict** what an example will print.
3. **Run** it and compare.
4. **Change** a value or condition and run it again.
5. **Rewrite** it from memory.

For programs with a written problem statement, try solving it before reading the code.

Here’s a small example that adds the numbers from 1 to 10:

```java
int sum = 0;

for (int i = 1; i <= 10; i++) {
    sum += i;   // same as: sum = sum + i
}

System.out.println("Sum = " + sum);   // Sum = 55
```

**Challenge:** Can you change it to add only the even numbers?

## 📚 Learning Resources

**Tutorials**

- [Dev.java: Learn Java](https://dev.java/learn/) – Oracle’s up-to-date tutorials, a good first stop
- [The Java Tutorials](https://docs.oracle.com/javase/tutorial/) – detailed lessons, written for Java 8, still useful for core ideas

**Practice**

- [Exercism Java Track](https://exercism.org/tracks/java) – free exercises with feedback

**Reference**

- [Java API Documentation](https://docs.oracle.com/en/java/javase/21/docs/api/) – look up built-in classes and methods (Java 21)
- [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html) – tips for writing tidy, consistent code

## 🗂️ Project Structure

```text
Java-Learning-Journey/
├── Notes/
│   ├── 01- Basics/                      # Notes on core concepts
│   └── 02 - Programming Essentials/     # Notes on control flow
├── Programs/
│   ├── basics/                          # Operators to OOP
│   └── programmingEssentials/           # Decisions, loops, jumps, patterns
├── .gitignore                           # Files Git should skip
└── README.md                            # You are here
```

Jump straight to the [notes](Notes/) or the [programs](Programs/).

## 🤝 Contribution Guidelines

Contributions are welcome, from fixing a typo to adding a new topic.

### Steps

1. **Fork** the repository (this makes your own copy on GitHub).
2. **Clone** your fork to your computer.
3. **Create a branch** for your change:
   ```bash
   git checkout -b add-array-examples
   ```
4. **Make your changes** and check that the code runs.
5. **Commit and push:**
   ```bash
   git add .
   git commit -m "Add beginner array examples"
   git push origin add-array-examples
   ```
6. **Open a pull request** and briefly describe what you changed.

### Recommendations

- Put each program in the matching topic folder.
- Use clear class names, following the folder’s numbering style.
- Make sure the file name matches the public class name.
- Add a short comment explaining the problem or concept.
- Share only notes and images that you wrote or have permission to share.

**Found a mistake or have an idea?** [Open an issue](https://github.com/SandeepB-2710/Java-Learning-Journey/issues). Questions from beginners are welcome too.

## 📄 License

This repository does **not have a license yet**. You can view and fork it on GitHub, but that does not automatically give permission to reuse or redistribute its content. Please contact the owner before doing so.

## 🌱 Keep Going!

Every programmer starts with small steps. Run one program today, change one line and see what happens. If this repository helps you, consider giving it a ⭐.

Happy coding!
