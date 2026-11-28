-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
-keep class com.frzy.control.** { *; }
-keepclassmembers class * {
    @kotlin.serialization.Serializable <fields>;
}
