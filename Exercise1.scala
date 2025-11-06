// Ex1.scala
// Author: Hajar
// Lab: Introduction to Scala – Exercise 1

object Ex1:
  // Basic sum function for an interval [lb, ub]
  def sum(lb: Int, ub: Int): Int =
    var total = 0
    for element <- lb to ub do
      total += element
    total

  // Functional version taking a function as parameter
  def sum2(func: Int => Int, lb: Int, ub: Int): Int =
    var total = 0
    for element <- lb to ub do
      total += func(element)
    total

  // Different functions to apply
  def id(i: Int): Int = i
  def square(i: Int): Int = i * i
  def cube(i: Int): Int = i * i * i
  def double(i: Int): Int = i * 2

  @main def runEx1(): Unit =
    println(s"Sum of numbers [1,10]: ${sum2(id, 1, 10)}")
    println(s"Sum of squares [1,10]: ${sum2(square, 1, 10)}")
    println(s"Sum of cubes [1,10]: ${sum2(cube, 1, 10)}")
    println(s"Sum of doubles [1,10]: ${sum2(double, 1, 10)}")
