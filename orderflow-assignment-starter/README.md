# OrderFlow Assignment

## Environment

Java 21

Apache Maven 3.9

Verify:

```bash
java -version
java version "21.0.11" 2026-04-21 LTS
Java(TM) SE Runtime Environment (build 21.0.11+9-LTS-211)
Java HotSpot(TM) 64-Bit Server VM (build 21.0.11+9-LTS-211, mixed mode, sharing)

mvn -v
Apache Maven 3.9.15 (98b2cdbfdb5f1ac8781f537ea9acccaed7922349)
Maven home: C:\Program Files\Apache\maven\apache-maven-3.9.15
Java version: 21.0.11, vendor: Oracle Corporation, runtime: C:\Program Files\Java\jdk-21.0.11
Default locale: en_IN, platform encoding: UTF-8
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## Build

```bash
mvn clean package
```

## Run Task 1

```bash
java -jar task1-workflow/target/task1-workflow-1.0.0.jar --events task1-workflow/sample-data/order-events.csv --definition task1-workflow/sample-data/workflow-definition.json --out-dir task1-workflow/out
```

## Outputs

* workflow-audit.jsonl
* invalid-events.log
* workflow-report.xlsx
* highlights.md
* anomalies.md

## Run Task 2

```bash
java -jar task2-pipeline/target/task2-pipeline-1.0.0.jar --input task2-pipeline/input/requests.jsonl --out-dir task2-pipeline/out
```

## Outputs

* parse-errors.log
* pipeline-summary.xlsx
* rejections.md
* request-timeline.txt

## Research Log

### Source 1

Apache POI Documentation

Used for Excel generation.

### Source 2

Java NIO Documentation

Used for file creation and writing.

## AI Usage Declaration

ChatGPT was used for brainstorming project structure, reviewing code patterns, and generating sample boilerplate. All
code was executed, tested, and modified locally before submission.

## Honesty Declaration

ChatGPT was used for brainstorming, project structure suggestions, and
boilerplate generation.

All code was reviewed, modified, compiled, executed, and validated locally.

No external LLM APIs were used in the application itself.
