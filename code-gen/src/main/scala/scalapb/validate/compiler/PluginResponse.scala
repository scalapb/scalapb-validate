package scalapb.validate.compiler

import com.google.protobuf.DescriptorProtos.Edition
import com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse
import protocgen.CodeGenResponse

private[compiler] object PluginResponse {
  def succeed(files: Seq[CodeGeneratorResponse.File]): CodeGenResponse =
    CodeGenResponse.succeed(
      files,
      Set(
        CodeGeneratorResponse.Feature.FEATURE_PROTO3_OPTIONAL,
        CodeGeneratorResponse.Feature.FEATURE_SUPPORTS_EDITIONS
      ),
      minimumEdition = Edition.EDITION_2023_VALUE,
      maximumEdition = Edition.EDITION_2026_VALUE
    )
}
