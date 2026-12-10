# myOwnGit

A lightweight implementation of Git written from scratch in Java. This project explores the internal architecture of version control systems, including content-addressable storage, object serialization, cryptographic hashing, compression, and reference management.

The goal is to build a functional version control system while applying object-oriented design, software engineering best practices, and automated testing.

## Features

### Implemented

- Repository initialization (`init`)
- Repository creation and validation
- Command dispatching using the Command design pattern
- Filesystem operations using Java NIO
- Centralized exception handling
- Automated testing with JUnit 5

### Planned

- Git object serialization and deserialization
- SHA-1 content hashing
- Zlib compression
- Content-addressable object storage
- Staging area management
- Commit history
- Branch and reference management
- Checkout and merge operations

## Technologies

| Technology | Purpose                         |
| ---------- | ------------------------------- |
| Java 21    | Core implementation             |
| Java NIO   | Filesystem operations           |
| JUnit 5    | Automated testing               |
| SHA-1      | Object identification (planned) |
| Zlib       | Object compression (planned)    |

## Project Structure

```text
myOwnGit/
├── src/
│   ├── Main.java
│   ├── commands/
│   │   ├── Command.java
│   │   └── InitCommand.java
│   ├── repository/
│   │   └── GitRepository.java
│   ├── objects/
│   │   ├── GitObject.java
│   │   ├── GitBlob.java
│   │   ├── GitTree.java
│   │   ├── GitCommit.java
│   │   └── GitTag.java
│   ├── storage/
│   ├── refs/
│   ├── index/
│   └── utils/
├── tests/
│   ├── commands/
│   │   └── InitCommandTest.java
│   └── repository/
│       └── GitRepositoryTest.java
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 21
- Git
- curl (for downloading test dependencies)

### Clone the Repository

```bash
git clone https://github.com/Hussain0327/myOwnGit.git
cd myOwnGit
```

### Compile

```bash
javac -d out -sourcepath src src/Main.java
```

### Initialize a Repository

```bash
java -cp out Main init /tmp/my-project
```

Expected output:

```text
Initialized empty Git repository in /tmp/my-project/.git
```

### Generated Repository Structure

```text
my-project/
└── .git/
    ├── HEAD
    ├── config
    ├── description
    ├── objects/
    └── refs/
        ├── heads/
        └── tags/
```

## Commands

| Command       | Description                      | Status      |
| ------------- | -------------------------------- | ----------- |
| `init`        | Initialize a repository          | Implemented |
| `hash-object` | Hash and store an object         | Planned     |
| `cat-file`    | Inspect stored objects           | Planned     |
| `add`         | Stage file changes               | Planned     |
| `status`      | Display repository status        | Planned     |
| `commit`      | Record staged changes            | Planned     |
| `log`         | Display commit history           | Planned     |
| `branch`      | Manage branches                  | Planned     |
| `checkout`    | Switch branches or restore files | Planned     |
| `tag`         | Manage tags                      | Planned     |
| `merge`       | Merge development histories      | Planned     |

## Testing

The project uses JUnit 5 to validate repository operations, command behavior, input validation, and exception handling.

### Install Test Dependencies

```bash
mkdir -p lib

curl -L -o lib/junit-platform-console-standalone.jar \
https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar
```

### Compile and Run Tests

```bash
javac -d out -sourcepath src src/Main.java

javac -cp "out:lib/*" -d out $(find tests -name "*.java")

java -jar lib/junit-platform-console-standalone.jar \
  execute --class-path out --scan-class-path
```

### Latest Test Results

| Test Suite        | Passed | Failed |
| ----------------- | -----: | -----: |
| GitRepositoryTest |      8 |      0 |
| InitCommandTest   |      3 |      0 |
| **Total**         | **11** |  **0** |

## Design Principles

- **Separation of concerns:** Independent components for command execution, repository management, and future storage operations.
- **Encapsulation:** Controlled access to internal repository state.
- **Polymorphism:** Extensible command execution through a common interface.
- **Immutability:** Immutable repository path fields.
- **Reliability:** Input validation, exception handling, and automated testing.
- **Maintainability:** Modular architecture with clearly defined responsibilities.

## Development Roadmap

### Phase 1: Repository Initialization

- [x] Repository abstraction
- [x] Repository creation and validation
- [x] Command interface
- [x] Init command
- [x] Command dispatcher
- [x] Initial automated testing

### Phase 2: Object Storage

- [ ] GitObject abstraction
- [ ] GitBlob implementation
- [ ] SHA-1 hashing
- [ ] Zlib compression
- [ ] ObjectStore implementation
- [ ] Hash-object command
- [ ] Cat-file command
- [ ] Automated testing

### Phase 3: Staging Area

- [ ] GitIndex implementation
- [ ] IndexEntry implementation
- [ ] Add command
- [ ] Status command

### Phase 4: Commits and History

- [ ] GitTree implementation
- [ ] GitCommit implementation
- [ ] Reference management
- [ ] Commit command
- [ ] Log command

### Phase 5: Branching and Merging

- [ ] Branch management
- [ ] Checkout command
- [ ] GitTag implementation
- [ ] Tag command
- [ ] Merge operations

## References

- [Git Internals](https://git-scm.com/book/en/v2/Git-Internals-Plumbing-and-Porcelain)
- [Git Documentation](https://git-scm.com/docs)
- [Java Documentation](https://docs.oracle.com/en/java/javase/21/)
- [JUnit Documentation](https://junit.org/junit5/docs/current/user-guide/)

## Author

**Hussain Raja**

[GitHub](https://github.com/Hussain0327)

---

This project is under active development and is intended for educational purposes. It is not yet a replacement for Git.
