name := "validate-example"

scalaVersion := "2.13.18"

ThisBuild / scalacOptions ++= Seq("-Xfatal-warnings", "-Xlint")

PB.protocVersion := "4.37.0"

Compile / PB.targets := Seq(
  scalapb.validate.preprocessor() -> (Compile / sourceManaged).value / "scalapb",
  scalapb.gen() -> (Compile / sourceManaged).value / "scalapb",
  scalapb.validate.gen() -> (Compile / sourceManaged).value / "scalapb"
)

libraryDependencies ++= Seq(
  "com.thesamet.scalapb" %% "scalapb-validate-core" % scalapb.validate.compiler.BuildInfo.version % "protobuf"
)
