Modern Chat - Java Socket Example
================================

Project overview
----------------

This is a minimal Java socket-based chat example containing a simple server and client (`ModernChatServer` and `ModernChatClient`). The project has been prepared to target Java 21 (LTS). It is intentionally small so you can run and inspect the network code and experiment with modern Java features.

Status
------

- Upgrade target: **Java 21 (LTS)**
- Project layout includes `src/main/java` with the main Java sources.

Prerequisites
-------------

- Java 21 JDK installed and on your `PATH`. Verify with:

```powershell
java -version
```

- (Optional) Maven if you prefer a `pom.xml` build instead of `javac`/`java` commands.

Project structure
-----------------

- `ModernChatClient.java` — client entrypoint (may also exist at repository root)
- `ModernChatServer.java` — server entrypoint (may also exist at repository root)
- `src/main/java/` — canonical Maven-style source layout (contains the same Java files)

Quick build & run (no build tool)
--------------------------------

From the project root, compile the sources and run the server and a client. These examples assume the source files are in `src\main\java`.

Compile:

```powershell
javac -d out src\main\java\ModernChatServer.java src\main\java\ModernChatClient.java
```

Run the server (in one terminal):

```powershell
java -cp out ModernChatServer
```

Run a client (in another terminal):

```powershell
java -cp out ModernChatClient
```

Notes:

- If the source files are at the repository root (top-level), adjust paths accordingly, for example:

```powershell
javac -d out ModernChatServer.java ModernChatClient.java
java -cp out ModernChatServer
```

- If you use packages in the source files, compile/run using the package layout or use Maven to handle compilation classpath.

Using Maven (optional)
----------------------

If you prefer Maven, add a `pom.xml` set to `maven-compiler-plugin` `release` or `source/target` 21 and run:

```powershell
mvn -v
mvn -DskipTests package
```

Recommended Maven snippet (example only):

```xml
<properties>
  <maven.compiler.release>21</maven.compiler.release>
</properties>
```

Troubleshooting
---------------

- `javac` errors about language level: ensure you are running Java 21 and not an older JDK. Use `java -version` and `javac -version` to verify.
- Port in use: if the server fails because the port is already in use, change the port in `ModernChatServer.java` or stop the process currently bound to that port.

Next steps / Recommendations
----------------------------

- Add a `pom.xml` to manage builds and target Java 21 explicitly if you want reproducible builds.
- Run the project with Java 21 and run basic manual tests: start server, open multiple clients, verify message flow.
- Optionally add a small integration test that starts the server and a client to verify connectivity.

License & Contact
-----------------

This repository contains example code. Use it freely for learning and experimentation. If you want help finishing the upgrade to a full Maven project (including `pom.xml` and automated builds), tell me and I will add it and run a local compilation check.

