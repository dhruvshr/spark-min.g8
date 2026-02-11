name := "$name$"

version := "0.1.0-SNAPSHOT"

scalaVersion := "2.13.17"

val sparkVersion = "4.1.1"

libraryDependencies ++= Seq(
  "org.apache.spark" %% "spark-sql" % sparkVersion,
  "org.apache.spark" %% "spark-core" % sparkVersion,
  "org.apache.spark" %% "spark-mllib" % sparkVersion
)

// Required so Spark runs correctly
fork := true

// Optional but useful for Spark
javaOptions ++= Seq(
  "-Xms512M",
  "-Xmx2G"
)
