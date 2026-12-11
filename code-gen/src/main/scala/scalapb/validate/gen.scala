package scalapb.validate

import protocbridge.Artifact
import scalapb.GeneratorOption
import protocbridge.SandboxedJvmGenerator

object gen {
  def apply(
      options: GeneratorOption*
  ): (SandboxedJvmGenerator, Seq[String]) =
    (
      SandboxedJvmGenerator.forModule(
        "scala",
        Artifact(
          "com.thesamet.scalapb",
          s"scalapb-validate-codegen_${scalapb.compiler.Version.scalaBinaryVersion}",
          scalapb.validate.compiler.BuildInfo.version
        ),
        "scalapb.validate.compiler.CodeGenerator$",
        scalapb.validate.compiler.CodeGenerator.suggestedDependencies
      ),
      options.map(_.toString)
    )

  def apply(
      options: Set[GeneratorOption] = Set.empty
  ): (SandboxedJvmGenerator, Seq[String]) = apply(options.toSeq: _*)
}
