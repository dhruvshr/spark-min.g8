# $name$

Minimal Spark 4.1.1 + Scala 2.13.17 project.

## Compile

    sbt compile

## Run

    sbt run

## Run in spark-shell

    sbt package
    spark-shell --jars target/scala-2.13/$name$_2.13-0.1.0-SNAPSHOT.jar
