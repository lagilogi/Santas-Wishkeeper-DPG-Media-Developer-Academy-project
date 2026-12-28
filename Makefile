build:
	mvn verify

run:
	mvn exec:java

test:
	mvn test

clean:
	mvn clean

re: clean build

rerun: clean build run

re-test: clean test