# Java Deserialization Vulnerability Demo

This project demonstrates the Java deserialization vulnerability.
It is based on the article: [Serialization and deserialization in Java: explaining the Java deserialize vulnerability](https://snyk.io/blog/serialization-and-deserialization-in-java-explaining-the-java-deserialize-vulnerability/).

## What is Java Serialization and Deserialization?

**Serialization** is the process of converting a Java object into a byte stream. This is useful for storing objects on disk or sending them over a network.

**Deserialization** is the reverse process of recreating an object from a byte stream.

For a class to be serializable, it must implement the `java.io.Serializable` interface.

## The Vulnerability

A Java deserialization vulnerability occurs when an attacker can manipulate the serialized data to execute arbitrary code on the server. This is possible because the deserialization process does not use the constructor to create the object. Instead, it uses reflection to set the fields of the object directly. This means that any validation logic in the constructor is bypassed.

An attacker can create a malicious object, serialize it, and then send it to the server. When the server deserializes the object, the malicious code is executed. This is often done using "gadget chains," which are sequences of existing classes in the application that can be used to trigger arbitrary code execution.

## Project Demo

This project is divided into two modules:

*   `java-serialization`: This module contains a simple Java application that serializes `CircleClass` and `CircleRecord` objects and sends them over a network socket.
*   `java-deserialization`: This module contains a simple Java application that listens for incoming connections, receives the serialized objects, and deserializes them.

This setup demonstrates a typical client-server application where objects are sent from a client to a server. An attacker could intercept the serialized data and replace it with a malicious payload.

## How to Run the Demo

1.  **Build the project:**
    ```bash
    mvn clean package
    ```

2.  **Run the deserialization server:**
    ```bash
    java -cp java-deserialization/target/java-deserialization-1.0-SNAPSHOT.jar NetworkDeserialization
    ```

3.  **Run the serialization client:**
    ```bash
    java -cp java-serialization/target/java-serialization-1.0-SNAPSHOT.jar NetworkSerialization
    ```

You will see the server deserialize the objects sent by the client.

## How to Prevent Java Deserialization Vulnerabilities

The best way to prevent this vulnerability is to avoid deserializing objects from untrusted sources. If you must deserialize objects, you can use one of the following techniques:

*   **Use a `ValidatingObjectInputStream`:** The Apache Commons IO library provides a `ValidatingObjectInputStream` that allows you to specify which classes are allowed to be deserialized.
*   **Use serialization filters:** Java 9 and later versions provide a mechanism for filtering incoming serialized data. You can create a filter that allows only specific classes to be deserialized.
*   **Override the `readObject()` method:** You can override the `readObject()` method in your serializable classes to prevent them from being deserialized.

Reference repo: [ysoserial](https://github.com/frohoff/ysoserial)