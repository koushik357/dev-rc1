FROM eclipse-temurin:21-jdk

WORKDIR /app
COPY PalindromeFive.java /app/PalindromeFive.java
RUN javac PalindromeFive.java

CMD ["java", "PalindromeFive"]
