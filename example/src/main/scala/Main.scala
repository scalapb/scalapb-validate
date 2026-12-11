package myexample

import myexample.proto3.{Person, PersonValidator}
import scalapb.validate.{Failure, ValidationFailure}

object Main {
  def main(args: Array[String]): Unit = {
    assert(
      PersonValidator.validate(Person(age = 12, name = Some("John"))) ==
        Failure(ValidationFailure("age", 12, "12 must be greater than or equal to 18"))
    )

    assert(
      PersonValidator.validate(Person(age = 20, name = None)) ==
        Failure(ValidationFailure("name", None, "is required"))
    )

    assert(
      PersonValidator
        .validate(
          Person(age = 20, name = Some("John"))
        )
        .isSuccess
    )
  }
}
