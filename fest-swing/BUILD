load("//tools/base/bazel:bazel.bzl", "iml_module")

# managed by go/iml_to_build
iml_module(
    name = "fest-swing",
    srcs = ["src/main/java"],
    iml_files = ["fest-swing.iml"],
    javacopts = ["-XepAllErrorsAsWarnings"],
    test_resources = ["src/test/resources"],
    test_srcs = ["src/test/java"],
    test_tags = ["manual"],
    visibility = ["//visibility:public"],
    # do not sort: must match IML order
    exports = ["//tools/swing-testing/fest-swing/lib:fest-reflect-2.0-SNAPSHOT"],
    # do not sort: must match IML order
    deps = [
        "//tools/swing-testing/fest-swing/lib:fest-reflect-2.0-SNAPSHOT",
        "//tools/swing-testing/fest-swing/lib:annotations-13.0",
        "//tools/swing-testing/fest-swing/lib:fest-assert-1.5.0-SNAPSHOT",
        "//tools/swing-testing/fest-swing/lib:fest-util-1.3.0-SNAPSHOT",
        "//tools/idea/.idea/libraries:JUnit4[test]",
        "//tools/idea/.idea/libraries:mockito[test]",
        "//tools/swing-testing/fest-swing/lib:MultithreadedTC-1.01[test]",
        "//tools/swing-testing/fest-swing/lib:jcip-annotations-1.0-1",
    ],
)

# managed by go/iml_to_build [unb]
iml_module(
    name = "unb.fest-swing",
    srcs = ["src/main/java"],
    bundled_deps = [
        "//tools/swing-testing/fest-swing/lib:unb.fest-reflect-2.0-SNAPSHOT",
        "//tools/swing-testing/fest-swing/lib:unb.annotations-13.0",
        "//tools/swing-testing/fest-swing/lib:unb.fest-assert-1.5.0-SNAPSHOT",
        "//tools/swing-testing/fest-swing/lib:unb.fest-util-1.3.0-SNAPSHOT",
        "//tools/swing-testing/fest-swing/lib:unb.jcip-annotations-1.0-1",
    ],
    iml_files = ["fest-swing.iml"],
    javacopts = ["-XepAllErrorsAsWarnings"],
    tags = [
        "manual",
        "unb",
    ],
    test_resources = ["src/test/resources"],
    test_srcs = ["src/test/java"],
    test_tags = ["manual"],
    visibility = ["//visibility:public"],
    exports = ["//tools/swing-testing/fest-swing/lib:unb.fest-reflect-2.0-SNAPSHOT"],
    # do not sort: must match IML order
    deps = [
        "//prebuilts/studio/intellij-sdk:studio-sdk",
        "//tools/swing-testing/fest-swing/lib:unb.fest-reflect-2.0-SNAPSHOT",
        "//tools/swing-testing/fest-swing/lib:unb.annotations-13.0",
        "//tools/swing-testing/fest-swing/lib:unb.fest-assert-1.5.0-SNAPSHOT",
        "//tools/swing-testing/fest-swing/lib:unb.fest-util-1.3.0-SNAPSHOT",
        "//tools/adt/idea/.idea/libraries:unb.mockito[test]",
        "//tools/swing-testing/fest-swing/lib:unb.MultithreadedTC-1.01[test]",
        "//tools/swing-testing/fest-swing/lib:unb.jcip-annotations-1.0-1",
    ],
)
