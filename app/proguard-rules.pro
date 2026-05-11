# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For about details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

-keep public class com.google.android.gms.ads.** {
  public *;
}
-keep public class com.google.ads.** {
  public *;
}
-keep class com.google.firebase.** {
  public *;
}

# ---- Fix for R8 missing classes during Android test build ----

# JNA is JVM-only, not available on Android
-dontwarn com.sun.jna.**

# Java instrumentation API not available on Android
-dontwarn java.lang.instrument.**
-dontwarn java.lang.Module
-dontwarn java.lang.ModuleLayer
-dontwarn java.lang.Runtime$Version
-dontwarn java.lang.module.**

# JDK Flight Recorder — not on Android
-dontwarn jdk.jfr.**

# FindBugs annotations
-dontwarn edu.umd.cs.findbugs.**

# Compose animation tooling (design-time only, not in runtime)
-dontwarn androidx.compose.animation.tooling.**

# Concurrent futures adapter
-dontwarn androidx.concurrent.futures.**