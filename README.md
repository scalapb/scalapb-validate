# scalapb-validate

Generate Scala validators for Protobuf messages using protoc-gen-validate rules.

## Running the test harness (Linux only)

PGV repo includes a comprehensive [test suite](https://github.com/envoyproxy/protoc-gen-validate/blob/master/tests/harness/executor/cases.go) defined over these [proto files](https://github.com/envoyproxy/protoc-gen-validate/tree/master/tests/harness/cases).

To run this test suite against scalapb-validate:

1. Run `./make_harness.sh`. This will download a prebuilt statically-compiled executor built from protoc-gen-validate that runs the test harness.

2. In SBT, run `e2eJVM2_13/test:runMain scalapb.validate.ScalaHarness`.

## Using scalapb-validate with ScalaPB 1.0

The 0.4 release line uses ScalaPB 1.0 and the matching PGV common protos.
The sbt example runs on sbt 1 and sbt 2 with sbt-protoc 1.1.0 and includes
both proto3 and Edition 2026 messages.

1. Add the generator and sbt plugin to `project/plugins.sbt`.
   ```scala
   addSbtPlugin("com.thesamet" % "sbt-protoc" % "1.1.0")
   libraryDependencies += "com.thesamet.scalapb" %% "compilerplugin" % "1.0.0"
   libraryDependencies += "com.thesamet.scalapb" %% "scalapb-validate-codegen" % "0.4.0"
   ```

1. Configure code generation in `build.sbt`.
   ```scala
   Compile / PB.targets := Seq(
     scalapb.gen() -> (Compile / sourceManaged).value / "scalapb",
     scalapb.validate.gen() -> (Compile / sourceManaged).value / "scalapb"
   )

   libraryDependencies +=
     "com.thesamet.scalapb" %% "scalapb-validate-core" % "0.4.0" % "protobuf"
   ```

1. import `validate/validate.proto` in your protobufs and set up validators as described in [protoc-gen-validate documentation](https://github.com/envoyproxy/protoc-gen-validate).

1. The generated code will generate a Validator object for each message class. For example, if you have a `Person` message, it will generate a `PersonValidator` object that has a `validate(instance: Person)` method that returns a validation [`Result`](https://github.com/scalapb/scalapb-validate/blob/master/core/src/main/scala/scalapb/validate/Validator.scala).

## Examples
See a full example at the [examples directory](https://github.com/scalapb/scalapb-validate/tree/master/example).
