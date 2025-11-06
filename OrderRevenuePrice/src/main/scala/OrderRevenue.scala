// Ex4.scala
// Author: Hajar
// Lab: Introduction to Scala – Exercise 4

import scala.io.Source

object OrderRevenue:
  def main(args: Array[String]): Unit =
    if args.length < 1 then
      println("Usage: scala OrderRevenue <productId>")
      sys.exit(1)

    val productId = args(0).toInt

    // Read the file
    val orderItems = Source.fromFile("part-00000").getLines()

    // Compute total revenue for the given product ID
    val orderRevenue = orderItems
      .filter(oi => oi.split(",")(1).toInt == productId)
      .map(oi => oi.split(",")(4).toFloat)
      .reduce(_ + _)

    println(s"Total revenue for product $productId: $orderRevenue")

