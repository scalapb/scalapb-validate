addSbtPlugin("com.thesamet" % "sbt-protoc" % "1.1.0")

libraryDependencies += "com.thesamet.scalapb" %% "compilerplugin" %
  sys.props.getOrElse("scalapb.version", "1.0.0")

val validateVersion = sys.props.getOrElse("scalapb.validate.version", "0.4.0")

libraryDependencies += "com.thesamet.scalapb" %% "scalapb-validate-codegen" % validateVersion
