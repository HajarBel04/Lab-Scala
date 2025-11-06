object Exercise1a {
  def main(args: Array[String]): Unit = {
    
    // 1. Sum of squared numbers in a given interval
    def sumSquares(lb: Int, ub: Int) = {
      var total = 0
      for (element <- lb to ub) {
        total += element * element
      }
      total
    }
    
    // 2. Sum of cubed numbers in a given interval
    def sumCubes(lb: Int, ub: Int) = {
      var total = 0
      for (element <- lb to ub) {
        total += element * element * element
      }
      total
    }
    
    // 3. Sum of numbers multiplied by 2 in a given interval
    def sumDoubles(lb: Int, ub: Int) = {
      var total = 0
      for (element <- lb to ub) {
        total += element * 2
      }
      total
    }
    
    // Test the functions
    println("Sum of squares [1,10]: " + sumSquares(1, 10))
    println("Sum of cubes [1,10]: " + sumCubes(1, 10))
    println("Sum of doubles [1,10]: " + sumDoubles(1, 10))
  }
}