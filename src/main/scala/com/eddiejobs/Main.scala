package com.eddiejobs

import com.eddiejobs.Person

object Main:

  @main def hello(): Unit =
    val person = new Person("Eddie", 30)
    +person
    -person
    // This would fail, since targetName annotation works only at bytecode level
    // person.makePositive()
    // person.makeNegative()
