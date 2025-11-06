import scala.io.Source

object Exercise3 {
  def main(args: Array[String]): Unit = {
    
    println("=== Example 1: Sum of even numbers squared [1, 100] ===")
    val l = (1 to 100).toList
    val f = l.filter(ele => ele % 2 == 0)
    val m = f.map(rec => rec * rec)
    val r = m.reduce((total, element) => total + element)
    println("Result: " + r)
    
    // Same result using chaining (more concise)
    val r2 = (1 to 100).toList
      .filter(ele => ele % 2 == 0)
      .map(rec => rec * rec)
      .reduce((total, element) => total + element)
    println("Result (chained): " + r2)
    
    
    println("\n=== Example 2: Working with order items from part-00000 ===")
    
    // Read the file part-00000
    val orderItems = Source.fromFile("part-00000").getLines.toList
    
    println("Total orders: " + orderItems.length)
    println("First order: " + orderItems(0))
    println("Data format: orderItemId, productId, orderId, quantity, subtotal, price")
    
    
    println("\n=== Step by step MapReduce for product ID 2 ===")
    
    // Step 1: Filter - Get only orders for product ID 2
    val orderItemsFilter = orderItems.filter(orderItem => 
      orderItem.split(",")(1).toInt == 2)
    
    println("\nStep 1 - Filter: Orders for product ID 2")
    println("Count: " + orderItemsFilter.length)
    orderItemsFilter.foreach(println)
    
    
    // Step 2: Map - Extract prices (5th column, index 4)
    val orderItemsMap = orderItemsFilter.map(orderItem => 
      orderItem.split(",")(4).toFloat)
    
    println("\nStep 2 - Map: Extracted prices")
    orderItemsMap.foreach(price => println("$" + price))
    
    
    // Step 3: Reduce - Sum all prices
    val orderRevenue = orderItemsMap.reduce((total, price) => total + price)
    
    println("\nStep 3 - Reduce: Total revenue")
    println(s"Total revenue for product ID 2: $$${orderRevenue}")
    
    
    println("\n=== Alternative methods to calculate sum ===")
    
    // Method 1: Using sum
    println("Using .sum(): $" + orderItemsMap.sum)
    
    // Method 2: Using for loop
    var total = 0.0f
    for (e <- orderItemsMap) total += e
    println("Using for loop: $" + total)
    
    
    println("\n=== Complete pipeline in one line ===")
    
    val revenue = Source.fromFile("part-00000").getLines.toList
      .filter(oi => oi.split(",")(1).toInt == 2)
      .map(oi => oi.split(",")(4).toFloat)
      .reduce((t, v) => t + v)
    
    println(s"Product 2 revenue: $$${revenue}")
    
    
    println("\n=== Calculate revenue for multiple products ===")
    
    for (productId <- List(1, 2, 4, 5, 7)) {
      val productRevenue = orderItems
        .filter(oi => oi.split(",")(1).toInt == productId)
        .map(oi => oi.split(",")(4).toFloat)
        .reduceOption((t, v) => t + v)  // Use reduceOption to handle empty results
      
      productRevenue match {
        case Some(rev) => println(s"Product $productId: $$${rev}")
        case None => println(s"Product $productId: No orders found")
      }
    }
  }
}