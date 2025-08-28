# Scala 3 @targetName Sample Project

A demonstration project showcasing the use of `@targetName` annotation in Scala 3 for creating Java-friendly method names while using Scala's operator syntax.

## 🎯 Project Overview

This project demonstrates:

- Scala 3's `@targetName` annotation for Java interoperability
- Unary operators (`unary_+` and `unary_-`) in Scala
- Modern Scala 3 braceless syntax
- Unit testing with MUnit
- Code formatting with Scalafmt

## 📁 Project Structure

```
scala3-reference-targetname-scratch/
├── src/
│   ├── main/
│   │   └── scala/
│   │       └── com/eddiejobs/
│   │           ├── Main.scala      # Main application entry point
│   │           └── Person.scala    # Person class that includes targetName annotation usage
│   └── test/
│       └── scala/
│           └── com/eddiejobs/
│               ├── MainTest.scala     # Main application tests
│               └── PersonTest.scala   # Person class tests
├── project/
│   └── build.properties           # SBT version configuration
├── .scalafmt.conf                  # Code formatting configuration
├── build.sbt                       # Build configuration
└── README.md                       # This file
```

## 🚀 Getting Started

### Prerequisites

- JDK 11 or higher
- SBT 1.11.5 or higher
- Scala 3.7.2 (managed by SBT)

### Installation

1. Clone the repository:

```bash
git clone <repository-url>
cd scala3-reference-targetname-scratch
```

2. Compile the project:

```bash
sbt compile
```

3. Run the application:

```bash
sbt run
```

4. Run tests:

```bash
sbt test
```

## 💡 Key Features

### Person Class with Unary Operators

The `Person` class demonstrates Scala's unary operators with `@targetName` annotations for Java interoperability:

```scala
class Person(name: String = "Anonymous", age: Int = 0):

  @targetName("makePositive")
  def unary_+ : Unit = println(s"$name is very positive! 😄")

  @targetName("makeNegative")
  def unary_- : Unit = println(s"$name is very negative! 😠")
```

### Usage Example

```scala
val person = new Person("Eddie", 30)
+person  // Prints: Eddie is very positive! 😄
-person  // Prints: Eddie is very negative! 😠
```

### @targetName Annotation

The `@targetName` annotation provides alternative names for methods when accessed from Java:

- `unary_+` → `makePositive()` in Java
- `unary_-` → `makeNegative()` in Java

This allows Java developers to use these methods with conventional method names while Scala developers can use the operator syntax.

## 🛠️ Development

### Code Formatting

The project uses Scalafmt for consistent code formatting:

```bash
# Format all files
scalafmt

# Check formatting without making changes
scalafmt --check
```

Configuration is in `.scalafmt.conf`:

- Scala 3 dialect
- 2-space indentation
- 100 character line limit
- Automatic import sorting

### Testing

Tests are written using MUnit framework:

```bash
# Run all tests
sbt test

# Run specific test suite
sbt "testOnly com.eddiejobs.PersonTest"

# Run tests with verbose output
sbt "testOnly com.eddiejobs.PersonTest -- --verbose"
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git switch -c feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📜 License

This project is for educational purposes and is provided as-is without any license.

## 🔗 Resources

- [Scala 3 Documentation](https://docs.scala-lang.org/scala3/)
- [@targetName Annotation](https://docs.scala-lang.org/scala3/reference/other-new-features/targetName.html)
- [MUnit Testing Framework](https://scalameta.org/munit/)
- [Scalafmt](https://scalameta.org/scalafmt/)
- [SBT Docs](https://www.scala-sbt.org/1.x/docs/)

## 👤 Author

Eddie Jobs

---

_This project demonstrates Scala 3 features for learning and reference purposes._
