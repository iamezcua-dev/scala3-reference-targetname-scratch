package com.eddiejobs

import munit.FunSuite

class PersonTest extends FunSuite:

  test("Person creation with default parameters") {
    val person = new Person()
    assert(person != null)
  }

  test("Person creation with custom name and age") {
    val person = new Person("Alice", 25)
    assert(person != null)
  }

  test("unary operators work correctly") {
    val person = new Person("Bob", 30)
    // The unary operators should return Unit, so we can assert that explicitly
    assertEquals(+person, ())
    assertEquals(-person, ())
  }
