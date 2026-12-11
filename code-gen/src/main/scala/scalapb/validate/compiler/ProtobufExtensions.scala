package scalapb.validate.compiler

import com.google.protobuf.{ExtensionLite, MessageLite}

private[compiler] object ProtobufExtensions {
  // Protobuf 4 exposes overlapping overloads for generated extensions in Scala.
  def asLiteExtension[M <: MessageLite, A](
      extension: ExtensionLite[M, A]
  ): ExtensionLite[M, A] =
    extension
}
