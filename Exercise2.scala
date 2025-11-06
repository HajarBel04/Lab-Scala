// Ex2.scala
// Author: Hajar
// Lab: Introduction to Scala – Exercise 2

// Version 1: Parameters are NOT class fields
class Order(orderId: Int, orderDate: String, orderCustomerId: Int, orderStatus: String):
  println("Je suis dans le constructeur")
  override def toString: String =
    s"Order($orderId, $orderDate, $orderCustomerId, $orderStatus)"

// Version 2: Using `val` to make them accessible (and immutable)
class OrderWithVal(val orderId: Int, val orderDate: String, val orderCustomerId: Int, val orderStatus: String):
  println("Je suis dans le constructeur")
  override def toString: String =
    s"Order($orderId, $orderDate, $orderCustomerId, $orderStatus)"

@main def runEx2(): Unit =
  println("=== Version without val ===")
  val order1 = new Order(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
  println(order1.toString)

  println("\n=== Version with val ===")
  val order2 = new OrderWithVal(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
  println(s"Order id: ${order2.orderId}")
  println(order2.toString)
