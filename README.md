# DAD_SamuelMontesMartel
Reusable JavaFX login component backed by MySQL with external configuration and JUnit tests.

# Overview
`Login` is a reusable Java + JavaFX packaged software component that provides a graphical user login interface, a registration view (`Registro.fxml`), and a database configuration screen (`ConnectionSQL.fxml`) backed by a MySQL database.

This component is intended for developers who want to integrate user authentication into a JavaFX desktop application without modifying the component source code. External applications can launch the login flow via `Login.JavaFX` and check authentication status using `JavaFX.isAuthenticated()` or `JavaFX.isValidated`.

Database connection and table parameters (`db.user`, `db.password`, `db.name`, `db.table`, `db.field.user`, `db.field.password`, `ip.Name`) are externalized in `configuracion.db.properties`.

# Dependencies
The component classes and resources have been developed and tested in an Ubuntu VirtualBox environment using JDK 21+, JavaFX SDK (`javafx-sdk-25.0.2`, modules `javafx.controls` and `javafx.fxml`), and MySQL Connector/J (`mysql-connector-j-9.7.0.jar`), along with a MySQL server instance.

# Usage
Download the component `.jar` file from [here](https://github.com/SamBlinders/DAD_SamuelMontesMartel/tree/main/HelloFX.jar), add it to your project classpath or IDE libraries, and import `Login.JavaFX` in your application.

The `.jar` includes the compiled classes, FXML views (`FXML.fxml`, `ConnectionSQL.fxml`, `Registro.fxml`), and component source files. You can inspect or extract its contents with:
`jar tf <component-jar-name>.jar`

# Doc
Javadoc documentation for the classes and methods under package `Login` is available [here](https://github.com/SamBlinders/DAD_SamuelMontesMartel/tree/main/docs/javadoc/index.html).

# Unitary tests
Unit tests for authentication state and database properties persistence have been written using **JUnit 4.13.2**.

Test source files are available [here](https://github.com/SamBlinders/DAD_SamuelMontesMartel/tree/main/test/LoginTest.java) (only test source code files are included for test submission, without duplicating component classes).
