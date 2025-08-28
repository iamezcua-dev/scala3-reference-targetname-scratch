package com.eddiejobs

import scala.annotation.targetName

class Person(name: String = "Anonymous", age: Int = 0):

  @targetName("makePositive")
  def unary_+ : Unit = println(s"$name is very positive! 😄")

  @targetName("makeNegative")
  def unary_- : Unit = println(s"$name is very negative! 😠")
