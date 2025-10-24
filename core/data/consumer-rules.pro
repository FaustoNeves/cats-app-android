# --- Keep data models (like BreedsResponse)
-keep class com.fausto.data.** { *; }

# --- Keep Kotlin serialization metadata
-keep class kotlinx.serialization.** { *; }
-keepclassmembers class * {
    @kotlinx.serialization.SerialName <fields>;
}
-keepattributes *Annotation*, InnerClasses, Signature