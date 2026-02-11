import org.apache.spark.sql.SparkSession

object Main {
  def main(args: Array[String]): Unit = {

    val spark = SparkSession.getActiveSession.getOrElse {
      SparkSession.builder()
        .appName("$name$")
        .master("local[*]")
        .getOrCreate()
    }
    import spark.implicits._

    val df = Seq(1, 2, 3).toDF("number")
    df.show()

    println("Hello, Spark!")

    if (SparkSession.getActiveSession.isEmpty) {
      spark.stop()
    }
  }
}
