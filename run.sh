javac -cp mysql-connector-j-8.3.0.jar -d bin $(find src -name "*.java")
java -cp bin:mysql-connector-j-8.3.0.jar Main