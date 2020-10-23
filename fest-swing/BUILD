load("//tools/base/bazel:bazel.bzl", "iml_module")

# managed by go/iml_to_build
iml_module(
    name = "fest-swing",
    srcs = ["src/main/java"],
    bundled_deps = [
        "//tools/swing-testing/fest-swing/lib:fest-reflect-2.0-SNAPSHOT",
        "//tools/swing-testing/fest-swing/lib:fest",
        "//tools/swing-testing/fest-swing/lib:jcip-annotations-1.0-1",
    ],
    iml_files = ["fest-swing.iml"],
    javacopts = ["-XepAllErrorsAsWarnings"],
    visibility = ["//visibility:public"],
    exports = ["//tools/swing-testing/fest-swing/lib:fest-reflect-2.0-SNAPSHOT"],
    # do not sort: must match IML order
    deps = [
        "//prebuilts/studio/intellij-sdk:studio-sdk",
        "//tools/swing-testing/fest-swing/lib:fest-reflect-2.0-SNAPSHOT",
        "//tools/swing-testing/fest-swing/lib:fest",
        "//tools/adt/idea/.idea/libraries:mockito[test]",
        "//tools/swing-testing/fest-swing/lib:MultithreadedTC-1.01[test]",
        "//tools/swing-testing/fest-swing/lib:jcip-annotations-1.0-1",
    ],
)
